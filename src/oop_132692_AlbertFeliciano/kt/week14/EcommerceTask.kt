package oop_132692_AlbertFeliciano.kt.week14

import java.io.File
import java.io.FileWriter
import java.io.PrintWriter

// --- SRP & DIP: Abstraksi & Implementasi Storage ---
interface OrderRepository {
    fun saveOrder(itemName: String, finalPrice: Double, customerType: String)
}

class CsvOrderRepository(private val filePath: String = "orders.csv") : OrderRepository {
    override fun saveOrder(itemName: String, finalPrice: Double, customerType: String) {
        PrintWriter(FileWriter(File(filePath), true)).use { writer ->
            writer.println("$itemName,$finalPrice,$customerType")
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

// --- Core Business Logic ---
class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
    fun processOrder(itemName: String, basePrice: Double, customerType: String) {
        val finalPrice = when (customerType) {
            "REGULAR" -> basePrice
            "VIP" -> basePrice * 0.90
            else -> basePrice
        }

        println("Memproses pesanan $itemName seharga $finalPrice")
        repo.saveOrder(itemName, finalPrice, customerType)
        notifier.sendNotification("Pesanan $itemName Anda telah dikonfirmasi!")
    }
}