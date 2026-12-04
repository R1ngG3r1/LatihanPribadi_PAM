
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val hasilTerbaru = rememberUpdatedState(hasil)
    return { hasilTerbaru.value(null) }
}
