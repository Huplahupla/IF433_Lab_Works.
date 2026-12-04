package oop_132692_AlbertFeliciano.week12

fun createBasicRunCatchingResult(): Result<Int> {
    return runCatching {
        "42X".toInt()
    }
}

fun testGetOrElseAndRecover(result: Result<Int>) {
    // Pattern: getOrElse
    val safeValue = result.getOrElse { -1 }
    println("Safe Value (getOrElse): $safeValue")

    // Pattern: recover (bisa mengubah tipe kegagalan jadi sukses)
    val recovered = result.recover { 0 }.getOrNull()
    println("Recovered Value: $recovered")
}