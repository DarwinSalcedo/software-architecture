package com.software.architecture.domain.model

/**
 * FASE 2.1 - Builder Pattern
 * 
 * Modelo de una orden de compra compleja
 * Tiene muchos campos opcionales, perfecto para el patrón Builder
 */
data class Order(
    val id: String,
    val customerId: String,
    val customerName: String,
    val customerEmail: String,
    val items: List<OrderItem>,
    val shippingAddress: Address,
    val billingAddress: Address?,
    val paymentMethod: PaymentMethod,
    val discountCode: String?,
    val notes: String?,
    val giftWrap: Boolean,
    val expressShipping: Boolean,
    val totalAmount: Double
)

data class OrderItem(
    val productId: String,
    val productName: String,
    val quantity: Int,
    val unitPrice: Double
) {
    val totalPrice: Double
        get() = quantity * unitPrice
}

data class Address(
    val street: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val country: String
)

enum class PaymentMethod {
    CREDIT_CARD,
    DEBIT_CARD,
    PAYPAL,
    CASH_ON_DELIVERY
}
