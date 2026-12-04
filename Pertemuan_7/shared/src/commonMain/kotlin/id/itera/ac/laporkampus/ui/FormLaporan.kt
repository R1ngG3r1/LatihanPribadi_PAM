package id.itera.ac.laporkampus.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }
    Column {
        KolomTeks("Judul", judul) { judul = it }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        Text("Pratinjau: $judul di $lokasi")
    }
}