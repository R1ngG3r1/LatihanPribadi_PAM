package id.itera.ac.laporkampus.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp

// commonMain/ui/Sapaan.kt

@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama",
        fontSize = 24.sp
    )
}

@Composable
fun App()
{
    SapaanPelapor(nama = "Rina")
}