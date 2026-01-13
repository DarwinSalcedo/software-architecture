package com.software.architecture.domain.discount

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Implementación de descuento por MONTO FIJO
 * 
 * ✅ Nueva estrategia agregada SIN modificar código existente
 * ✅ Demuestra extensibilidad del sistema
 */
class FixedAmountDiscountStrategy(
    private val discountAmount: Double
) : DiscountStrategy {
    
    init {
        require(discountAmount >= 0) {
            "Discount amount must be non-negative"
        }
    }
    
    override fun calculateDiscount(price: Double): Double {
        // El descuento no puede ser mayor al precio
        return minOf(discountAmount, price)
    }
    
    override fun getDiscountName(): String {
        return "Fixed Amount Discount"
    }
    
    override fun getDescription(): String {
        return "$${discountAmount.toInt()} off"
    }
}
