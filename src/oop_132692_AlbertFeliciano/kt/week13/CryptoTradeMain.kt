package oop_132692_AlbertFeliciano.kt.week13

import java.io.File

fun main() {
    val mockTrades = listOf(
        TradeRecord(1, "BTCUSDT", "Long", 500.0, 125.50),
        TradeRecord(2, "ETHUSDT", "Short", 300.0, -45.20),
        TradeRecord(3, "SOLUSDT", "Long", 200.0, 80.70)
    )

    saveTrades(mockTrades, "crypto_trades.csv")
    File("crypto_trades.csv").appendText("CORRUPT_ID, DOGEUSDT, Hold, XX, YY\n")

    val loadedData = loadTrades("crypto_trades.csv")
    val totalPnl = loadedData.sumOf { it.pnl }

    println("=== VALID TRADE HISTORY ===")
    loadedData.forEach { println(it) }
    println("==== TOTAL PnL BERSIH: $$totalPnl ====")
}