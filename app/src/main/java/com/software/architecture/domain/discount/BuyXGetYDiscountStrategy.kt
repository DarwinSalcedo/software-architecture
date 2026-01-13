package com.software.architecture.domain.discount

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Implementación de descuento "Compra X, Lleva Y"
 * Ejemplo: Compra 2, Lleva 3 (el tercero gratis)
 * 
 * ✅ Estrategia compleja agregada SIN tocar código existente
 * ✅ Demuestra que OCP permite agregar lógica compleja fácilmente
 */
class BuyXGetYDiscountStrategy(
    private val buyQuantity: Int,
    private val getQuantity: Int,
    private val unitPrice: Double
) : DiscountStrategy {
    
    init {
        require(buyQuantity > 0) { "Buy quantity must be positive" }
        require(getQuantity > 0) { "Get quantity must be positive" }
        require(unitPrice > 0) { "Unit price must be positive" }
    }
    
    override fun calculateDiscount(price: Double): Double {
        // Calcula cuántos items gratis se obtienen
        val totalItems = (price / unitPrice).toInt()
        val freeItems = (totalItems / (buyQuantity + getQuantity)) * getQuantity
        return freeItems * unitPrice
    }
    
    override fun getDiscountName(): String {
        return "Buy $buyQuantity Get $getQuantity"
    }
    
    override fun getDescription(): String {
        return "Buy $buyQuantity, Get $getQuantity free"
    }
}
