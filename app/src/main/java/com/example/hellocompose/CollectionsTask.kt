package com.example.hellocompose

data class Mahasiswa(
    val nim: String,
    val nama: String,
    val ipk: Double
)

sealed class ResultState {
    data class Success(
        val data: List<Mahasiswa>
    ) : ResultState()

    data class Error(
        val message: String
    ) : ResultState()
}

fun prosesMahasiswa(): ResultState {

    val mahasiswa = listOf(
        Mahasiswa("22001", "Budi", 3.70),
        Mahasiswa("22002", "Ali", 3.20),
        Mahasiswa("22003", "Cici", 3.90),
        Mahasiswa("22004", "Dian", 3.55),
        Mahasiswa("22005", "Eka", 3.10)
    )

    val hasil = mahasiswa
        .filter { it.ipk >= 3.5 }
        .sortedBy { it.nama }

    return if (hasil.isNotEmpty()) {
        ResultState.Success(hasil)
    } else {
        ResultState.Error("Tidak ada mahasiswa dengan IPK >= 3.5")
    }
}

fun tampilkanHasilMahasiswa() {

    when (val result = prosesMahasiswa()) {

        is ResultState.Success -> {
            println("Mahasiswa dengan IPK >= 3.5:")

            result.data.forEach {
                println(
                    "${it.nim} - ${it.nama} - IPK ${it.ipk}"
                )
            }
        }

        is ResultState.Error -> {
            println(result.message)
        }
    }
}