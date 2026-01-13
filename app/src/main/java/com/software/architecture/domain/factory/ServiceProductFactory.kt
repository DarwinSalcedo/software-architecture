package com.software.architecture.domain.factory

import com.software.architecture.domain.model.Product

/**
 * FASE 2.3 - Factory Pattern
 * 
 * Factory para crear Servicios
 * 
 * ✅ Encapsula la lógica de creación de servicios
 * ✅ Genera automáticamente duración, ubicación
 */
class ServiceProductFactory : ProductFactory {
    
    private var productCounter = 0
    
    override fun createProduct(
        name: String,
        price: Double,
        description: String
    ): Product.ServiceProduct {
        productCounter++
        
        return Product.ServiceProduct(
            id = "SERV-${System.currentTimeMillis()}-$productCounter",
            name = name,
            price = price,
            description = description,
            duration = calculateDuration(price),
            location = determineLocation(name),
            requiresAppointment = true
        )
    }
    
    override fun getProductType(): String = "Service"
    
    /**
     * Calcula duración basada en precio
     */
    private fun calculateDuration(price: Double): String {
        return when {
            price < 50 -> "30 minutes"
            price < 100 -> "1 hour"
            price < 200 -> "2 hours"
            else -> "Half day"
        }
    }
    
    /**
     * Determina ubicación basada en nombre
     */
    private fun determineLocation(name: String): String {
        return when {
            name.contains("online", ignoreCase = true) -> "Online"
            name.contains("home", ignoreCase = true) -> "At your location"
            else -> "Our office"
        }
    }
}
