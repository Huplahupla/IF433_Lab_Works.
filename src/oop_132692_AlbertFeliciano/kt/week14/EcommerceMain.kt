package oop_132692_AlbertFeliciano.kt.week14

fun main() {
    val orderRepo = CsvOrderRepository("orders.csv")
    val emailNotifier = EmailNotifier()
    val processor = SafeOrderProcessor(orderRepo, emailNotifier)

    println("=== ORDER 1 (REGULAR) ===")
    processor.processOrder("Mechanical Keyboard", 1000000.0, RegularPricing())

    println("\n=== ORDER 2 (VIP) ===")
    processor.processOrder("Gaming Mouse", 500000.0, VipPricing())
}