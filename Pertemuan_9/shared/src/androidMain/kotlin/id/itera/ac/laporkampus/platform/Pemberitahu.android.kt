
package id.itera.ac.laporkampus.platform

import android.Manifest
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat

@Composable
actual fun rememberPemberitahu(
    hasil: (Boolean) -> Unit
): (String, String) -> Unit {
    val context = LocalContext.current
    val hasilTerbaru = rememberUpdatedState(hasil)
    var tertunda by remember { mutableStateOf<Pair<String, String>?>(null) }

    fun tampilkan(judul: String, isi: String) {
        val berhasil = runCatching {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channelId = "status_laporan"

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId, "Status Laporan",
                    NotificationManager.IMPORTANCE_DEFAULT
                )
                manager.createNotificationChannel(channel)
            }

            val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Notification.Builder(context, channelId)
            } else {
                Notification.Builder(context)
            }

            val notifikasi = builder
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle(judul)
                .setContentText(isi)
                .setAutoCancel(true)
                .build()

            manager.notify(1, notifikasi)
        }.isSuccess

        hasilTerbaru.value(berhasil)
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { diizinkan ->
        val pesan = tertunda
        tertunda = null

        if (diizinkan && pesan != null) {
            tampilkan(pesan.first, pesan.second)
        } else {
            hasilTerbaru.value(false)
        }
    }

    return { judul, isi ->
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(
                context, Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            tertunda = judul to isi
            izin.launch(Manifest.permission.POST_NOTIFICATIONS)
        } else {
            tampilkan(judul, isi)
        }
    }
}
