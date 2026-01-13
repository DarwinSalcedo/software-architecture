package com.software.architecture.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.software.architecture.domain.model.Product
import com.software.architecture.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * FASE 1.5 - Dependency Inversion Principle (DIP)
 * 
 * ✅ MÓDULO DE ALTO NIVEL - ViewModel
 * 
 * Este ViewModel depende del Use Case (abstracción),
 * NO conoce nada sobre InMemoryProductRepository.
 * 
 * ✅ DIP: La dependencia apunta hacia la abstracción,
 * permitiendo flexibilidad y testabilidad.
 */
class ProductViewModel(
    private val getProductsUseCase: GetProductsUseCase  // ✅ Depende de abstracción
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<ProductUiState>(ProductUiState.Loading)
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()
    
    init {
        loadProducts()
    }
    
    fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            try {
                val products = getProductsUseCase()
                _uiState.value = ProductUiState.Success(products)
            } catch (e: Exception) {
                _uiState.value = ProductUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun filterByCategory(category: String) {
        viewModelScope.launch {
            _uiState.value = ProductUiState.Loading
            try {
                val products = getProductsUseCase(category)
                _uiState.value = ProductUiState.Success(products)
            } catch (e: Exception) {
                _uiState.value = ProductUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
}

sealed class ProductUiState {
    object Loading : ProductUiState()
    data class Success(val products: List<Product>) : ProductUiState()
    data class Error(val message: String) : ProductUiState()
}
