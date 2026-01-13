package com.software.architecture.di

import com.software.architecture.data.repository.InMemoryProductRepository
import com.software.architecture.domain.repository.ProductRepository
import com.software.architecture.domain.usecase.GetProductsUseCase
import com.software.architecture.presentation.viewmodel.ProductViewModel

/**
 * FASE 1.5 - Dependency Inversion Principle (DIP)
 * 
 * ✅ DEPENDENCY INJECTION CONTAINER (Manual)
 * 
 * Este objeto centraliza la creación de dependencias.
 * Aquí es donde "invertimos" las dependencias:
 * - Los módulos de alto nivel reciben abstracciones
 * - Las implementaciones concretas se inyectan aquí
 * 
 * En producción, esto sería reemplazado por Hilt/Koin.
 */
object DependencyContainer {
    
    // ✅ Implementación concreta (bajo nivel)
    private val productRepository: ProductRepository by lazy {
        InMemoryProductRepository()
    }
    
    // ✅ Use Case (alto nivel) recibe abstracción
    private val getProductsUseCase: GetProductsUseCase by lazy {
        GetProductsUseCase(productRepository)
    }
    
    // ✅ ViewModel (alto nivel) recibe abstracción
    fun provideProductViewModel(): ProductViewModel {
        return ProductViewModel(getProductsUseCase)
    }
}
