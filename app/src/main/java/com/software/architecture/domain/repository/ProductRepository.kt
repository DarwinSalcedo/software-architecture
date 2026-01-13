package com.software.architecture.domain.repository

import com.software.architecture.domain.model.Product

/**
 * FASE 1.5 - Dependency Inversion Principle (DIP)
 * 
 * ✅ ABSTRACCIÓN (Interfaz) - Módulo de alto nivel
 * 
 * Esta interfaz define el CONTRATO para acceder a productos.
 * Los módulos de alto nivel (UseCases, ViewModels) dependen de esta abstracción,
 * NO de implementaciones concretas.
 * 
 * Principio DIP:
 * "Los módulos de alto nivel no deben depender de módulos de bajo nivel.
 * Ambos deben depender de abstracciones."
 */
interface ProductRepository {
    
    /**
     * Obtiene todos los productos
     */
    suspend fun getAllProducts(): List<Product>
    
    /**
     * Obtiene un producto por ID
     */
    suspend fun getProductById(id: String): Product?
    
    /**
     * Busca productos por categoría
     */
    suspend fun getProductsByCategory(category: String): List<Product>
    
    /**
     * Guarda un producto
     */
    suspend fun saveProduct(product: Product)
}
