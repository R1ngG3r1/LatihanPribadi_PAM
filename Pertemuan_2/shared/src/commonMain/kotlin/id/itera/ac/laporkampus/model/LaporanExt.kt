package id.itera.ac.laporkampus.model

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Laporan Ditolak"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"
fun Laporan.adaFoto(): Boolean = !fotourl.isNullOrBlank()