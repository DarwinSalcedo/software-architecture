package com.software.architecture.domain.discount

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Implementación de descuento por PORCENTAJE
 * 
 * ✅ Esta clase puede ser creada SIN modificar código existente
 * ✅ Extiende la funcionalidad sin tocar DiscountStrategy
 */
class PercentageDiscountStrategy(
    private val percentage: Double
) : DiscountStrategy {
    
    init {
        require(percentage in 0.0..100.0) {
            "Percentage must be between 0 and 100"
        }
    }
    
    override fun calculateDiscount(price: Double): Double {
        return price * (percentage / 100.0)
    }
    
    override fun getDiscountName(): String {
        return "Percentage Discount"
    }
    
    override fun getDescription(): String {
        return "${percentage.toInt()}% off"
    }
}
