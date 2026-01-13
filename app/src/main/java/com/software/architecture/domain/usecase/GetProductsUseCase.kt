package com.software.architecture.domain.usecase

import com.software.architecture.domain.model.Product
import com.software.architecture.domain.repository.ProductRepository

/**
 * FASE 1.5 - Dependency Inversion Principle (DIP)
 * 
 * ✅ MÓDULO DE ALTO NIVEL - Use Case
 * 
 * Este Use Case depende de la ABSTRACCIÓN (ProductRepository),
 * NO de la implementación concreta (InMemoryProductRepository).
 * 
 * ✅ DIP: Podemos cambiar la implementación del repositorio
 * (de InMemory a Room, a Retrofit, etc.) sin modificar este Use Case.
 */
class GetProductsUseCase(
    private val repository: ProductRepository  // ✅ Depende de abstracción
) {
    
    /**
     * Obtiene todos los productos
     */
    suspend operator fun invoke(): List<Product> {
        return repository.getAllProducts()
    }
    
    /**
     * Obtiene productos por categoría
     */
    suspend operator fun invoke(category: String): List<Product> {
        return repository.getProductsByCategory(category)
    }
}
