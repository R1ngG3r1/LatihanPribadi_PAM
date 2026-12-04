package id.itera.ac.laporkampus.model

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"
fun List<Laporan>.belumDitangani(): List<Laporan> = filter {
    it.status is StatusLaporan.Baru
}