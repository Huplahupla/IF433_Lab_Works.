package oop_132692_AlbertFeliciano.kt.week10

fun main() {
    val coinRepo = WalletRepository<Coin>()
    coinRepo.add(Coin("BTC", 1.5))
    coinRepo.add(Coin("ETH", 10.0))
    coinRepo.add(Coin("USDT", 500.0))

    val response = ApiResponse("200 OK", coinRepo.getAll())

    println("Status: ${response.status}")
    response.data.forEach {
        println("Koin: ${it.name}, Saldo: ${it.balance}")
    }

    val txRepo = WalletRepository<Transaction>()
    txRepo.add(Transaction("TX1001", 0.5))
    txRepo.add(Transaction("TX1002", 2.0))

    println("\nSemua data arsitektur crypto generik berhasil diuji tanpa error type-casting!")
}