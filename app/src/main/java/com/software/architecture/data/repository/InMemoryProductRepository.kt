package com.software.architecture.data.repository

import com.software.architecture.domain.model.Product
import com.software.architecture.domain.repository.ProductRepository
import kotlinx.coroutines.delay

/**
 * FASE 1.5 - Dependency Inversion Principle (DIP)
 * 
 * ✅ IMPLEMENTACIÓN CONCRETA - Módulo de bajo nivel
 * 
 * Esta clase implementa la abstracción ProductRepository.
 * Simula una fuente de datos en memoria (podría ser Room, Retrofit, etc.)
 * 
 * ✅ DIP: Esta implementación depende de la abstracción (ProductRepository),
 * no al revés. Los módulos de alto nivel NO conocen esta clase directamente.
 */
class InMemoryProductRepository : ProductRepository {
    
    private val products = mutableListOf<Product>().apply {
        addAll(Product.createSamples())
    }
    
    override suspend fun getAllProducts(): List<Product> {
        // Simular latencia de red/base de datos
        delay(500)
        return products.toList()
    }
    
    override suspend fun getProductById(id: String): Product? {
        delay(300)
        return products.find { it.id == id }
    }
    
    override suspend fun getProductsByCategory(category: String): List<Product> {
        delay(400)
        return products.filter { it.category == category }
    }
    
    override suspend fun saveProduct(product: Product) {
        delay(200)
        val index = products.indexOfFirst { it.id == product.id }
        if (index >= 0) {
            products[index] = product
        } else {
            products.add(product)
        }
    }
}
