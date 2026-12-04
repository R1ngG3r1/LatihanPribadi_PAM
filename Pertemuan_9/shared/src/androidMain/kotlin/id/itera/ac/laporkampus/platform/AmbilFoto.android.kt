
package id.itera.ac.laporkampus.platform

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val context = LocalContext.current
    val hasilTerbaru = rememberUpdatedState(hasil)

    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        val foto = bitmap?.let {
            ByteArrayOutputStream().use { output ->
                it.compress(Bitmap.CompressFormat.JPEG, 90, output)
                output.toByteArray()
            }
        }
        hasilTerbaru.value(foto)
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        if (diizinkan) kamera.launch(null)
        else hasilTerbaru.value(null)
    }

    return {
        if (ContextCompat.checkSelfPermission(
                context, Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            kamera.launch(null)
        } else {
            izin.launch(Manifest.permission.CAMERA)
        }
    }
}
