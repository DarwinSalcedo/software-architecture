package com.software.architecture.domain.model

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * Modelo de una orden de compra en el E-commerce
 */
data class Order(
    val id: String,
    val customerId: String,
    val customerEmail: String,
    val items: List<OrderItem>,
    val totalAmount: Double,
    val status: OrderStatus,
    val shippingAddress: String,
    val createdAt: Long = System.currentTimeMillis()
)

data class OrderItem(
    val productId: String,
    val productName: String,
    val quantity: Int,
    val price: Double
)

enum class OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
