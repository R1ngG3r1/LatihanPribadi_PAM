
package id.itera.ac.laporkampus.platform

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
actual fun rememberLokasiSekarang(hasil: (Koordinat?) -> Unit): () -> Unit {
    val context = LocalContext.current
    val hasilTerbaru = rememberUpdatedState(hasil)

    fun ambilLokasi() {
        val lokasi = runCatching {
            val manager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
            val daftar = listOf(
                LocationManager.GPS_PROVIDER,
                LocationManager.NETWORK_PROVIDER
            )

            daftar.mapNotNull { provider ->
                if (manager.isProviderEnabled(provider))
                    manager.getLastKnownLocation(provider)
                else null
            }.maxByOrNull { it.time }
        }.getOrNull()

        hasilTerbaru.value(lokasi?.let {
            Koordinat(it.latitude, it.longitude)
        })
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) ambilLokasi()
        else hasilTerbaru.value(null)
    }

    return {
        if (ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_COARSE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            ambilLokasi()
        } else {
            izin.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
        }
    }
}
