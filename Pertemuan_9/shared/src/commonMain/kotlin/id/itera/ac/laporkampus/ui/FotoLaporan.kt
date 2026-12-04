package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.itera.ac.laporkampus.model.Laporan

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        FotoAtauKosong(laporan.fotourl)
        LabelStatus(laporan.status)
    }
}