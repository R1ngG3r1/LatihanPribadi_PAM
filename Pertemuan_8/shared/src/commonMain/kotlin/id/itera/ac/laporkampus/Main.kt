package id.itera.ac.laporkampus

import id.itera.ac.laporkampus.data.pantauStatus
import id.itera.ac.laporkampus.model.StatusLaporan
import id.itera.ac.laporkampus.model.label
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.runBlocking

fun main() {
    val semua = banyak
    val baru = semua.filter { it.status is StatusLaporan.Baru }
    val judul = semua.map { it.judul }
    val terbaru = semua.sortedByDescending { it.id }
    val perLokasi = semua.groupBy { it.lokasi }
    val adaFoto = semua.count { it.fotourl != null }
    println(baru.size)
    println(judul)
    println(terbaru.map { it.id })
    println(adaFoto)
}