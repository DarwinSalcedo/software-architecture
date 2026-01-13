package com.software.architecture.domain.model

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * Modelo de un pago
 */
data class Payment(
    val amount: Double,
    val currency: String = "USD",
    val description: String
)

data class PaymentResult(
    val success: Boolean,
    val transactionId: String?,
    val message: String,
    val processingFee: Double = 0.0
)
