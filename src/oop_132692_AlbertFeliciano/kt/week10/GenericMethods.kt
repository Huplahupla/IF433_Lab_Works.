package oop_132692_AlbertFeliciano.kt.week10

fun <T> printData(data: T) {
    println("Data yang diterima: $data")

    fun <T> processData(input: T): T {
        return input
    }
}