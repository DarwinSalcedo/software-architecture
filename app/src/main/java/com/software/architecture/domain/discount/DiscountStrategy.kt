package com.software.architecture.domain.discount

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Esta interfaz está ABIERTA para EXTENSIÓN:
 * - Puedes crear nuevas implementaciones sin modificar código existente
 * 
 * Esta interfaz está CERRADA para MODIFICACIÓN:
 * - No necesitas cambiar esta interfaz para agregar nuevos descuentos
 * 
 * ✅ Ventajas:
 * - Agregar nuevos descuentos no requiere modificar código existente
 * - Cada estrategia es independiente y testeable
 * - Cumple con el principio de responsabilidad única (SRP también)
 */
interface DiscountStrategy {
    
    /**
     * Calcula el descuento aplicable a un precio
     * @param price Precio original del producto
     * @return Monto del descuento a aplicar
     */
    fun calculateDiscount(price: Double): Double
    
    /**
     * Nombre descriptivo del descuento
     */
    fun getDiscountName(): String
    
    /**
     * Descripción del descuento para mostrar al usuario
     */
    fun getDescription(): String
}
