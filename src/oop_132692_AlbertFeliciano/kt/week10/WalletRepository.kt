package oop_132692_AlbertFeliciano.kt.week10

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items
    }

    fun searchByName(name: String): T? {
        return items.find { item ->
            (item as? Coin)?.name == name
        }
    }
}