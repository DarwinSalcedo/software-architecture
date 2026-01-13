package com.software.architecture.domain.payment

import com.software.architecture.domain.model.Payment
import com.software.architecture.domain.model.PaymentResult

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * Estrategia de pago en Efectivo (Cash on Delivery)
 * 
 * ✅ Implementa PaymentStrategy
 * ✅ Lógica específica de pago en efectivo
 */
class CashOnDeliveryPaymentStrategy : PaymentStrategy {
    
    override fun processPayment(payment: Payment): PaymentResult {
        // Sin validación necesaria
        // Sin fee de procesamiento
        
        val transactionId = "COD-${System.currentTimeMillis()}"
        
        return PaymentResult(
            success = true,
            transactionId = transactionId,
            message = "Order confirmed. Pay ${payment.amount} ${payment.currency} on delivery",
            processingFee = 0.0
        )
    }
    
    override fun getMethodName(): String = "Cash on Delivery"
    
    override fun getDescription(): String = "Pay with cash when you receive your order"
    
    override fun getProcessingFee(): Double = 0.0 // Sin fee
}
