package com.software.architecture.domain.payment

import com.software.architecture.domain.model.Payment
import com.software.architecture.domain.model.PaymentResult

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * Estrategia de pago con PayPal
 * 
 * ✅ Implementa PaymentStrategy
 * ✅ Lógica específica de PayPal
 */
class PayPalPaymentStrategy(
    private val email: String,
    private val password: String
) : PaymentStrategy {
    
    override fun processPayment(payment: Payment): PaymentResult {
        // Validar cuenta PayPal
        if (!isValidEmail(email)) {
            return PaymentResult(
                success = false,
                transactionId = null,
                message = "Invalid PayPal email",
                processingFee = 0.0
            )
        }
        
        // Calcular fee (3.5%)
        val fee = payment.amount * getProcessingFee()
        
        // Simular procesamiento
        val transactionId = "PP-${System.currentTimeMillis()}"
        
        return PaymentResult(
            success = true,
            transactionId = transactionId,
            message = "Payment processed successfully via PayPal",
            processingFee = fee
        )
    }
    
    override fun getMethodName(): String = "PayPal"
    
    override fun getDescription(): String = "Pay with PayPal ($email)"
    
    override fun getProcessingFee(): Double = 0.035 // 3.5%
    
    private fun isValidEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
}
