package id.itera.ac.laporkampus

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import id.itera.ac.laporkampus.model.Laporan
import id.itera.ac.laporkampus.model.StatusLaporan
import id.itera.ac.laporkampus.ui.DaftarLaporan
import id.itera.ac.laporkampus.ui.LayarDaftar

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

@Composable
fun App() = MaterialTheme {
    DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
}