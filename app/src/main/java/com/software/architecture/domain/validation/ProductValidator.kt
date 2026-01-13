package com.software.architecture.domain.validation

/**
 * FASE 1.1 - Single Responsibility Principle (SRP)
 * 
 * Esta clase tiene UNA SOLA RESPONSABILIDAD: Validar datos de productos.
 * 
 * ✅ Ventajas:
 * - Testeable sin dependencias de Android Framework
 * - Reutilizable en ViewModels, UseCases, Workers
 * - Fácil de mantener: cambios en reglas de validación solo afectan esta clase
 */
class ProductValidator {
    
    sealed class ValidationResult {
        object Success : ValidationResult()
        data class Error(val message: String) : ValidationResult()
    }
    
    /**
     * Valida el nombre del producto
     * Reglas:
     * - No puede estar vacío
     * - Debe tener al menos 3 caracteres
     */
    fun validateName(name: String): ValidationResult {
        return when {
            name.isBlank() -> ValidationResult.Error("Product name is required")
            name.length < 3 -> ValidationResult.Error("Name must be at least 3 characters")
            else -> ValidationResult.Success
        }
    }
    
    /**
     * Valida el precio del producto
     * Reglas:
     * - Debe ser un número válido
     * - Debe ser mayor a 0
     * - No puede exceder 999,999.99
     */
    fun validatePrice(priceText: String): ValidationResult {
        val price = priceText.toDoubleOrNull()
        
        return when {
            price == null -> ValidationResult.Error("Invalid price format")
            price <= 0 -> ValidationResult.Error("Price must be greater than zero")
            price > 999999.99 -> ValidationResult.Error("Price exceeds maximum allowed")
            else -> ValidationResult.Success
        }
    }
    
    /**
     * Convierte texto a precio (Double)
     * Retorna null si el formato es inválido
     */
    fun parsePrice(priceText: String): Double? {
        return priceText.toDoubleOrNull()
    }
}
