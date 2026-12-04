package id.itera.ac.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import id.itera.ac.laporkampus.model.Laporan
import id.itera.ac.laporkampus.ui.FormLaporanScreen

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

@Composable
fun App() = MaterialTheme {
    FormLaporanScreen()
}