package com.software.architecture.domain.payment

import com.software.architecture.domain.model.Payment
import com.software.architecture.domain.model.PaymentResult

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * Procesador de Pagos que usa Strategy Pattern
 * 
 * ✅ Acepta cualquier PaymentStrategy
 * ✅ Puede cambiar estrategia en runtime
 * ✅ No conoce detalles de implementación
 */
class PaymentProcessor(
    private var strategy: PaymentStrategy
) {
    
    /**
     * Procesa un pago usando la estrategia actual
     */
    fun processPayment(payment: Payment): PaymentResult {
        return strategy.processPayment(payment)
    }
    
    /**
     * Cambia la estrategia de pago en runtime
     * ✅ Demuestra la flexibilidad del Strategy Pattern
     */
    fun setStrategy(newStrategy: PaymentStrategy) {
        this.strategy = newStrategy
    }
    
    /**
     * Obtiene información de la estrategia actual
     */
    fun getCurrentMethodInfo(): String {
        return "${strategy.getMethodName()}: ${strategy.getDescription()}"
    }
    
    /**
     * Obtiene el fee de la estrategia actual
     */
    fun getCurrentFee(): Double {
        return strategy.getProcessingFee()
    }
}
