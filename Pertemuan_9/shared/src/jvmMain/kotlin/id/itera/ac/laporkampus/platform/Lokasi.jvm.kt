
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState

@Composable
actual fun rememberLokasiSekarang(hasil: (Koordinat?) -> Unit): () -> Unit {
    val hasilTerbaru = rememberUpdatedState(hasil)
    return { hasilTerbaru.value(null) }
}
