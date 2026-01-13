package com.software.architecture.domain.model

/**
 * FASE 2.3 - Factory Pattern
 * 
 * Jerarquía de productos con diferentes tipos
 */
sealed class Product {
    abstract val id: String
    abstract val name: String
    abstract val price: Double
    abstract val description: String
    
    /**
     * Producto Físico - Requiere envío
     */
    data class PhysicalProduct(
        override val id: String,
        override val name: String,
        override val price: Double,
        override val description: String,
        val weight: Double,
        val dimensions: String,
        val requiresShipping: Boolean = true
    ) : Product()
    
    /**
     * Producto Digital - Descarga inmediata
     */
    data class DigitalProduct(
        override val id: String,
        override val name: String,
        override val price: Double,
        override val description: String,
        val downloadUrl: String,
        val fileSize: String,
        val format: String
    ) : Product()
    
    /**
     * Servicio - Requiere programación
     */
    data class ServiceProduct(
        override val id: String,
        override val name: String,
        override val price: Double,
        override val description: String,
        val duration: String,
        val location: String,
        val requiresAppointment: Boolean = true
    ) : Product()
}
