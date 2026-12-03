package id.itera.ac.laporkampus

import id.itera.ac.laporkampus.data.ambilLaporan
import id.itera.ac.laporkampus.data.ambilRiwayat
import id.itera.ac.laporkampus.data.muatAman
import id.itera.ac.laporkampus.data.pantauStatus
import id.itera.ac.laporkampus.model.StatusLaporan
import id.itera.ac.laporkampus.model.label
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    println(muatAman(7))
    println(muatAman(0))
    pantauStatus(7)
        .onEach { if (it is StatusLaporan.Selesai) error("koneksi putus") }
        .map { it.label() }
        .catch { emit("Status tidak bisa dimuat") }
        .collect { println(it) }
}