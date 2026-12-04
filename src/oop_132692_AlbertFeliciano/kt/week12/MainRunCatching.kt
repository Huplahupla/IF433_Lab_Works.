package oop_132692_AlbertFeliciano.week12

fun main() {
    println("=== TEST RUNCATCHING ===")
    val result = createBasicRunCatchingResult()
    testGetOrElseAndRecover(result)

    // Chaining onSuccess & onFailure
    runCatching {
        "100".toInt()
    }.onSuccess { v ->
        println("Berhasil dikonversi: $v")
    }.onFailure { e ->
        println("Gagal konversi: ${e.message}")
    }
}