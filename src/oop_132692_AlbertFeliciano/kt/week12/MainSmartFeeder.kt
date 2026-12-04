package oop_132692_AlbertFeliciano.week12

fun main() {
    var currentKibbleStock = 50

    // Jadwal Makan 1: Eksekusi dengan Multiple Catch & Finally
    try {
        currentKibbleStock = dispenseKibble(
            requestedGram = 80,
            availableGram = currentKibbleStock,
            isJammed = false
        )
    } catch (e: DispenserJamException) {
        println("Peringatan Dispenser: ${e.message}")
    } catch (e: FoodEmptyException) {
        println("Peringatan Stok: ${e.message}")
    } catch (e: Exception) {
        println("Error Umum: ${e.message}")
    } finally {
        println("Siklus pengecekan dispenser pagi selesai.")
    }
}