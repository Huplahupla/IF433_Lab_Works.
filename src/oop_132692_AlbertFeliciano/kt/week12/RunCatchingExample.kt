package oop_132692_AlbertFeliciano.week12

fun createBasicRunCatchingResult(): Result<Int> {
    return runCatching {
        "42X".toInt()
    }
}