package com.software.architecture.domain.payment

import com.software.architecture.domain.model.Payment
import com.software.architecture.domain.model.PaymentResult

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * ❌ PROBLEMA SIN STRATEGY:
 * 
 * fun processPayment(payment: Payment, method: String): PaymentResult {
 *     return when (method) {
 *         "CREDIT_CARD" -> {
 *             // Lógica de tarjeta de crédito
 *             // Validar número, CVV, fecha...
 *             // Aplicar fee 2.9%
 *         }
 *         "PAYPAL" -> {
 *             // Lógica de PayPal
 *             // Validar cuenta
 *             // Aplicar fee 3.5%
 *         }
 *         "CASH" -> {
 *             // Sin validación
 *             // Sin fee
 *         }
 *         else -> error("Unknown method")
 *     }
 * }
 * 
 * Problemas:
 * - Función gigante con múltiples responsabilidades
 * - Viola OCP: agregar método requiere modificar función
 * - Difícil de testear cada método independientemente
 * 
 * ✅ SOLUCIÓN CON STRATEGY:
 * 
 * interface PaymentStrategy {
 *     fun processPayment(payment: Payment): PaymentResult
 * }
 * 
 * class CreditCardStrategy : PaymentStrategy { ... }
 * class PayPalStrategy : PaymentStrategy { ... }
 * class CashStrategy : PaymentStrategy { ... }
 * 
 * // Uso:
 * val strategy: PaymentStrategy = CreditCardStrategy()
 * val result = strategy.processPayment(payment)
 * 
 * Ventajas:
 * - Cada estrategia es independiente
 * - Fácil agregar nuevos métodos (OCP)
 * - Testeable individualmente
 * - Intercambiable en runtime
 */

/**
 * ✅ STRATEGY INTERFACE
 * 
 * Define el contrato para todas las estrategias de pago
 */
interface PaymentStrategy {
    
    /**
     * Procesa un pago usando esta estrategia
     */
    fun processPayment(payment: Payment): PaymentResult
    
    /**
     * Nombre del método de pago
     */
    fun getMethodName(): String
    
    /**
     * Descripción del método
     */
    fun getDescription(): String
    
    /**
     * Fee de procesamiento (porcentaje)
     */
    fun getProcessingFee(): Double
}
