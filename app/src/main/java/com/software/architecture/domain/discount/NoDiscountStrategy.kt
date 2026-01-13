package com.software.architecture.domain.discount

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Implementación de "Sin Descuento" (Null Object Pattern)
 * 
 * ✅ Evita validaciones null en el código
 * ✅ Proporciona un comportamiento por defecto seguro
 */
class NoDiscountStrategy : DiscountStrategy {
    
    override fun calculateDiscount(price: Double): Double {
        return 0.0
    }
    
    override fun getDiscountName(): String {
        return "No Discount"
    }
    
    override fun getDescription(): String {
        return "Regular price"
    }
}
