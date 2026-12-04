package id.itera.ac.laporkampus

expect fun getPlatform(): String
val nama = "Hafidz Raihan Putra Anfa"
val nim = "124140108"
    fun sapaan(): String =
        "halo $nama dengan nim $nim dari  ${getPlatform()}"