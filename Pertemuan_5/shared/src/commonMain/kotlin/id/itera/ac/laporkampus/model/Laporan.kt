package id.itera.ac.laporkampus.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotourl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

