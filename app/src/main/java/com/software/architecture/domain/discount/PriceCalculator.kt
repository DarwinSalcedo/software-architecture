package com.software.architecture.domain.discount

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Calculadora de precios que usa Strategy Pattern
 * 
 * ✅ CERRADA para modificación: No necesita cambiar cuando agregamos descuentos
 * ✅ ABIERTA para extensión: Acepta cualquier DiscountStrategy
 * 
 * Esta clase demuestra el poder de OCP:
 * - Puede trabajar con descuentos que aún no existen
 * - No necesita conocer los detalles de cada descuento
 * - Delega el cálculo a la estrategia correspondiente
 */
class PriceCalculator(
    private val discountStrategy: DiscountStrategy = NoDiscountStrategy()
) {
    
    /**
     * Calcula el precio final aplicando el descuento
     */
    fun calculateFinalPrice(originalPrice: Double): Double {
        require(originalPrice >= 0) { "Price must be non-negative" }
        
        val discount = discountStrategy.calculateDiscount(originalPrice)
        return originalPrice - discount
    }
    
    /**
     * Obtiene el monto del descuento aplicado
     */
    fun getDiscountAmount(originalPrice: Double): Double {
        require(originalPrice >= 0) { "Price must be non-negative" }
        
        return discountStrategy.calculateDiscount(originalPrice)
    }
    
    /**
     * Obtiene información del descuento aplicado
     */
    fun getDiscountInfo(): String {
        return "${discountStrategy.getDiscountName()}: ${discountStrategy.getDescription()}"
    }
    
    /**
     * Cambia la estrategia de descuento en tiempo de ejecución
     * ✅ Esto demuestra la flexibilidad del patrón Strategy
     */
    fun withDiscount(newStrategy: DiscountStrategy): PriceCalculator {
        return PriceCalculator(newStrategy)
    }
}
