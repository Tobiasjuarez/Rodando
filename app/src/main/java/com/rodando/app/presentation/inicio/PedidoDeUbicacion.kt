package com.rodando.app.presentation.inicio

import android.app.Activity
import android.content.Context
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.core.location.LocationManagerCompat
import com.google.android.gms.common.api.ResolvableApiException
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.rodando.app.data.sensors.Permisos
import com.rodando.app.data.sensors.UbicacionGps

/** Por qué no se puede iniciar un viaje todavía. */
enum class SinUbicacion {
    /** El conductor rechazó el permiso de ubicación. */
    PERMISO,

    /** La ubicación del teléfono (o el GPS) está apagada y no se quiso activar. */
    APAGADA
}

/**
 * Devuelve la acción de "Iniciar viaje": pide los permisos que falten y, si la ubicación
 * del teléfono está apagada, muestra el diálogo del sistema para activarla con un toque.
 * Llama a [onListo] cuando todo está en orden.
 *
 * Para registrar el recorrido alcanza con el GPS, que no necesita conexión. Por eso, si Play
 * Services dice que no se puede usar la máxima precisión (pasa con el modo avión o sin Wi-Fi ni
 * datos, porque esa precisión también usa redes), pero la ubicación y el GPS están prendidos,
 * el viaje arranca igual (RNF01). Si el GPS tarda en encontrar la posición, lo avisa
 * Viaje en curso; sin conexión, además, se ve el aviso de arriba de todas las pantallas.
 */
@Composable
fun rememberPedidoDeUbicacion(onListo: () -> Unit, onSinUbicacion: (SinUbicacion) -> Unit): () -> Unit {
    val contexto = LocalContext.current
    val listo by rememberUpdatedState(onListo)
    val sinUbicacion by rememberUpdatedState(onSinUbicacion)

    val activarUbicacion =
        rememberLauncherForActivityResult(ActivityResultContracts.StartIntentSenderForResult()) { resultado ->
            when {
                resultado.resultCode == Activity.RESULT_OK -> listo()
                gpsPrendido(contexto) -> listo()
                else -> sinUbicacion(SinUbicacion.APAGADA)
            }
        }

    fun revisarUbicacionActivada() {
        val pedido = LocationSettingsRequest.Builder().addLocationRequest(UbicacionGps.pedido()).build()
        LocationServices.getSettingsClient(contexto).checkLocationSettings(pedido)
            .addOnSuccessListener { listo() }
            .addOnFailureListener { error ->
                when {
                    // Ubicación y GPS prendidos: lo que falta es la precisión extra de las redes.
                    gpsPrendido(contexto) -> listo()
                    // Ubicación apagada de verdad: el diálogo del sistema la activa con un toque.
                    error is ResolvableApiException ->
                        activarUbicacion.launch(IntentSenderRequest.Builder(error.resolution).build())
                    else -> sinUbicacion(SinUbicacion.APAGADA)
                }
            }
    }

    val pedirPermisos =
        rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            if (Permisos.tieneUbicacion(contexto)) revisarUbicacionActivada() else sinUbicacion(SinUbicacion.PERMISO)
        }

    return {
        if (Permisos.faltaAlguno(contexto)) pedirPermisos.launch(Permisos.paraViaje) else revisarUbicacionActivada()
    }
}

/** La ubicación del teléfono está prendida y el GPS disponible (no depende de la conexión). */
private fun gpsPrendido(contexto: Context): Boolean {
    val ubicacion = contexto.getSystemService(LocationManager::class.java) ?: return false
    return LocationManagerCompat.isLocationEnabled(ubicacion) &&
        ubicacion.isProviderEnabled(LocationManager.GPS_PROVIDER)
}
