package com.software.architecture.domain.factory

import com.software.architecture.domain.model.Product

/**
 * FASE 2.3 - Factory Pattern
 * 
 * ❌ PROBLEMA SIN FACTORY:
 * 
 * // Cliente debe conocer todos los detalles de creación
 * val product = when (type) {
 *     "PHYSICAL" -> Product.PhysicalProduct(
 *         id = generateId(),
 *         name = name,
 *         price = price,
 *         description = desc,
 *         weight = calculateWeight(),
 *         dimensions = calculateDimensions(),
 *         requiresShipping = true
 *     )
 *     "DIGITAL" -> Product.DigitalProduct(
 *         id = generateId(),
 *         name = name,
 *         price = price,
 *         description = desc,
 *         downloadUrl = generateUrl(),
 *         fileSize = calculateSize(),
 *         format = detectFormat()
 *     )
 *     // ...
 * }
 * 
 * Problemas:
 * - Cliente conoce detalles de construcción
 * - Lógica de creación duplicada
 * - Difícil mantener consistencia
 * 
 * ✅ SOLUCIÓN CON FACTORY:
 * 
 * val factory = ProductFactory.getFactory(type)
 * val product = factory.createProduct(name, price, description)
 * 
 * Ventajas:
 * - Encapsula lógica de creación
 * - Cliente solo conoce interfaz
 * - Fácil agregar nuevos tipos
 */

/**
 * ✅ FACTORY INTERFACE
 * 
 * Define el contrato para todas las factories
 */
interface ProductFactory {
    
    /**
     * Crea un producto con los parámetros básicos
     */
    fun createProduct(
        name: String,
        price: Double,
        description: String
    ): Product
    
    /**
     * Nombre del tipo de producto
     */
    fun getProductType(): String
    
    companion object {
        /**
         * Factory Method para obtener la factory apropiada
         */
        fun getFactory(type: String): ProductFactory {
            return when (type.uppercase()) {
                "PHYSICAL" -> PhysicalProductFactory()
                "DIGITAL" -> DigitalProductFactory()
                "SERVICE" -> ServiceProductFactory()
                else -> throw IllegalArgumentException("Unknown product type: $type")
            }
        }
    }
}
