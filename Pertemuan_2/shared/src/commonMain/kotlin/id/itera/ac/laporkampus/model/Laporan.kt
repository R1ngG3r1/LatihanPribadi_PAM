package id.itera.ac.laporkampus.model

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotourl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

fun main(){
    val a = Laporan(7, "Proyektor rusak", "Gku 1", null)
    val b = a.copy(judul = "Proyektor rusak total")
    println(a.judul)
    println(b.judul)
    println(a == Laporan(7, "Proyektor rusak", "Gku 1", null))
}