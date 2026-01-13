package com.software.architecture.domain.payment

import com.software.architecture.domain.model.Payment
import com.software.architecture.domain.model.PaymentResult

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * Estrategia de pago con Tarjeta de Crédito
 * 
 * ✅ Implementa PaymentStrategy
 * ✅ Lógica específica de tarjetas de crédito
 */
class CreditCardPaymentStrategy(
    private val cardNumber: String,
    private val cardHolder: String,
    private val expiryDate: String,
    private val cvv: String
) : PaymentStrategy {
    
    override fun processPayment(payment: Payment): PaymentResult {
        // Validar tarjeta
        if (!isValidCardNumber(cardNumber)) {
            return PaymentResult(
                success = false,
                transactionId = null,
                message = "Invalid card number",
                processingFee = 0.0
            )
        }
        
        if (!isValidCVV(cvv)) {
            return PaymentResult(
                success = false,
                transactionId = null,
                message = "Invalid CVV",
                processingFee = 0.0
            )
        }
        
        // Calcular fee (2.9% + $0.30)
        val fee = payment.amount * getProcessingFee() + 0.30
        
        // Simular procesamiento
        val transactionId = "CC-${System.currentTimeMillis()}"
        
        return PaymentResult(
            success = true,
            transactionId = transactionId,
            message = "Payment processed successfully via Credit Card",
            processingFee = fee
        )
    }
    
    override fun getMethodName(): String = "Credit Card"
    
    override fun getDescription(): String = 
        "Pay with Credit Card (${cardNumber.takeLast(4).padStart(cardNumber.length, '*')})"
    
    override fun getProcessingFee(): Double = 0.029 // 2.9%
    
    private fun isValidCardNumber(number: String): Boolean {
        // Validación simple: 16 dígitos
        return number.length == 16 && number.all { it.isDigit() }
    }
    
    private fun isValidCVV(cvv: String): Boolean {
        return cvv.length == 3 && cvv.all { it.isDigit() }
    }
}
