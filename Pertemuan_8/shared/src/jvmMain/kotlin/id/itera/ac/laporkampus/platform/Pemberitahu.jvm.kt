
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState

@Composable
actual fun rememberPemberitahu(
    hasil: (Boolean) -> Unit
): (String, String) -> Unit {
    val hasilTerbaru = rememberUpdatedState(hasil)

    return { judul, isi ->
        println("Notifikasi: $judul - $isi")
        hasilTerbaru.value(true)
    }
}
