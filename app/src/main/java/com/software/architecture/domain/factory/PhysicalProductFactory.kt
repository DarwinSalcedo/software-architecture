package com.software.architecture.domain.factory

import com.software.architecture.domain.model.Product

/**
 * FASE 2.3 - Factory Pattern
 * 
 * Factory para crear Productos Físicos
 * 
 * ✅ Encapsula la lógica de creación de productos físicos
 * ✅ Genera automáticamente peso, dimensiones, etc.
 */
class PhysicalProductFactory : ProductFactory {
    
    private var productCounter = 0
    
    override fun createProduct(
        name: String,
        price: Double,
        description: String
    ): Product.PhysicalProduct {
        productCounter++
        
        return Product.PhysicalProduct(
            id = "PHYS-${System.currentTimeMillis()}-$productCounter",
            name = name,
            price = price,
            description = description,
            weight = calculateWeight(price),
            dimensions = calculateDimensions(price),
            requiresShipping = true
        )
    }
    
    override fun getProductType(): String = "Physical Product"
    
    /**
     * Lógica de negocio: estimar peso basado en precio
     */
    private fun calculateWeight(price: Double): Double {
        return when {
            price < 50 -> 0.5
            price < 200 -> 2.0
            price < 500 -> 5.0
            else -> 10.0
        }
    }
    
    /**
     * Lógica de negocio: estimar dimensiones basado en precio
     */
    private fun calculateDimensions(price: Double): String {
        return when {
            price < 50 -> "10x10x5 cm"
            price < 200 -> "30x20x10 cm"
            price < 500 -> "50x40x30 cm"
            else -> "100x80x60 cm"
        }
    }
}
