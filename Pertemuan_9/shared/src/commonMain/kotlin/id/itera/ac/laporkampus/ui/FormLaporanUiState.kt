package id.itera.ac.laporkampus.ui

import id.itera.ac.laporkampus.model.Laporan

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {

    val bisaKirim: Boolean
        get() = judul.isNotBlank() &&
                lokasi.isNotBlank() && !sedangMengirim
}

fun FormLaporanUiState.keLaporan() =
    Laporan(0, judul, lokasi, null)