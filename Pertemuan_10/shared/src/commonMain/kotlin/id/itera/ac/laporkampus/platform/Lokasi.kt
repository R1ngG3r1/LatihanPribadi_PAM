
package id.itera.ac.laporkampus.platform

import androidx.compose.runtime.Composable

data class Koordinat(val lat: Double, val lon: Double)

@Composable
expect fun rememberLokasiSekarang(hasil: (Koordinat?) -> Unit): () -> Unit
