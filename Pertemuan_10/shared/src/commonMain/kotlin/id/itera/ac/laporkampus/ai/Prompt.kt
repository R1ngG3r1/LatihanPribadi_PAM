
package id.itera.ac.laporkampus.ai

val KATEGORI = listOf("AC", "Listrik", "Bangunan", "Lainnya")
val GEDUNG = listOf("GKU 1", "GKU 2", "Perpustakaan", "Lainnya")
val URGENSI = listOf("Rendah", "Sedang", "Tinggi")

fun susunPrompt(deskripsi: String): String = buildString {
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    appendLine()
    appendLine("Gedung: ${GEDUNG.joinToString()}")
    appendLine("Kategori: ${KATEGORI.joinToString()}")
    appendLine("Urgensi Tinggi bila membahayakan orang.")
    appendLine()
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    appendLine()
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti")
    appendLine("""{"kategori":"Listrik","gedung":"GKU 2","urgensi":"Rendah"}""")
    append("Deskripsi pelapor: $deskripsi")
}
