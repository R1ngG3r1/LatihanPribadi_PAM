
package id.itera.ac.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val kategori: String,
    val gedung: String,
    val urgensi: String,
    val alasan: String = ""
)
