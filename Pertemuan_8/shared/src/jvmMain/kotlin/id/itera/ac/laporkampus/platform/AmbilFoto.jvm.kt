
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import java.awt.FileDialog
import java.awt.Frame

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val hasilTerbaru = rememberUpdatedState(hasil)

    return {
        val dialog = FileDialog(
            null as Frame?, "Pilih foto bukti", FileDialog.LOAD
        )
        dialog.isVisible = true

        val foto = dialog.files.firstOrNull()
        val bytes = runCatching { foto?.readBytes() }.getOrNull()
        hasilTerbaru.value(bytes)

        dialog.dispose()
    }
}
