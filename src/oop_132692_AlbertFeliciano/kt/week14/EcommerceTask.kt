package oop_132692_AlbertFeliciano.kt.week14

import java.io.File
import java.io.FileWriter
import java.io.PrintWriter

// --- SRP & DIP: Abstraksi & Implementasi Storage ---
interface OrderRepository {
    fun saveOrder(itemName: String, finalPrice: Double, strategyName: String)
}

class CsvOrderRepository(private val filePath: String = "orders.csv") : OrderRepository {
    override fun saveOrder(itemName: String, finalPrice: Double, strategyName: String) {
        PrintWriter(FileWriter(File(filePath), true)).use { writer ->
            writer.println("$itemName,$finalPrice,$strategyName")
        }
    }
}

// --- SRP & DIP: Abstraksi & Implementasi Notifikasi ---
interface NotificationService {
    fun sendNotification(message: String)
}

class EmailNotifier : NotificationService {
    override fun sendNotification(message: String) {
        println("Email terkirim: $message")
    }
}

// --- OCP: Abstraksi & Implementasi Strategi Harga ---
interface PricingStrategy {
    val name: String
    fun calculate(price: Double): Double
}

class RegularPricing : PricingStrategy {
    override val name: String = "REGULAR"
    override fun calculate(price: Double): Double = price
}

class VipPricing : PricingStrategy {
    override val name: String = "VIP"
    override fun calculate(price: Double): Double = price * 0.90
}

// --- Core Business Logic (Mematuhi SRP, OCP, & DIP) ---
class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, pricingStrategy: PricingStrategy) {
        val finalPrice = pricingStrategy.calculate(basePrice)

        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder(itemName, finalPrice, pricingStrategy.name)
        notifier.sendNotification("Pesanan $itemName Anda telah dikonfirmasi!")
    }
}