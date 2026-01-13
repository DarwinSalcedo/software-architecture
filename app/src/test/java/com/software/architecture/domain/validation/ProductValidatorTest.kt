package com.software.architecture.domain.validation

import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

/**
 * FASE 1.1 - Single Responsibility Principle (SRP)
 * 
 * ✅ VENTAJA CLAVE: Ahora podemos testear la lógica de validación
 * sin necesidad de instanciar Activities, Fragments o Composables.
 * 
 * Esto es IMPOSIBLE cuando la lógica está mezclada con la UI.
 */
class ProductValidatorTest {
    
    private lateinit var validator: ProductValidator
    
    @Before
    fun setup() {
        validator = ProductValidator()
    }
    
    // ========== Tests para validateName() ==========
    
    @Test
    fun `validateName returns error when name is blank`() {
        val result = validator.validateName("")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
        assertEquals(
            "Product name is required", 
            (result as ProductValidator.ValidationResult.Error).message
        )
    }
    
    @Test
    fun `validateName returns error when name has only spaces`() {
        val result = validator.validateName("   ")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
    }
    
    @Test
    fun `validateName returns error when name is too short`() {
        val result = validator.validateName("AB")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
        assertEquals(
            "Name must be at least 3 characters",
            (result as ProductValidator.ValidationResult.Error).message
        )
    }
    
    @Test
    fun `validateName returns success for valid name with exactly 3 characters`() {
        val result = validator.validateName("ABC")
        
        assertTrue(result is ProductValidator.ValidationResult.Success)
    }
    
    @Test
    fun `validateName returns success for valid name`() {
        val result = validator.validateName("Laptop")
        
        assertTrue(result is ProductValidator.ValidationResult.Success)
    }
    
    // ========== Tests para validatePrice() ==========
    
    @Test
    fun `validatePrice returns error for empty string`() {
        val result = validator.validatePrice("")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
        assertEquals(
            "Invalid price format",
            (result as ProductValidator.ValidationResult.Error).message
        )
    }
    
    @Test
    fun `validatePrice returns error for non-numeric input`() {
        val result = validator.validatePrice("abc")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
    }
    
    @Test
    fun `validatePrice returns error for negative price`() {
        val result = validator.validatePrice("-10.0")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
        assertEquals(
            "Price must be greater than zero",
            (result as ProductValidator.ValidationResult.Error).message
        )
    }
    
    @Test
    fun `validatePrice returns error for zero price`() {
        val result = validator.validatePrice("0")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
    }
    
    @Test
    fun `validatePrice returns error for price exceeding maximum`() {
        val result = validator.validatePrice("1000000.00")
        
        assertTrue(result is ProductValidator.ValidationResult.Error)
        assertEquals(
            "Price exceeds maximum allowed",
            (result as ProductValidator.ValidationResult.Error).message
        )
    }
    
    @Test
    fun `validatePrice returns success for valid price`() {
        val result = validator.validatePrice("99.99")
        
        assertTrue(result is ProductValidator.ValidationResult.Success)
    }
    
    @Test
    fun `validatePrice returns success for maximum allowed price`() {
        val result = validator.validatePrice("999999.99")
        
        assertTrue(result is ProductValidator.ValidationResult.Success)
    }
    
    @Test
    fun `validatePrice returns success for minimum valid price`() {
        val result = validator.validatePrice("0.01")
        
        assertTrue(result is ProductValidator.ValidationResult.Success)
    }
    
    // ========== Tests para parsePrice() ==========
    
    @Test
    fun `parsePrice returns null for invalid input`() {
        val price = validator.parsePrice("invalid")
        
        assertNull(price)
    }
    
    @Test
    fun `parsePrice returns null for empty string`() {
        val price = validator.parsePrice("")
        
        assertNull(price)
    }
    
    @Test
    fun `parsePrice returns correct value for valid input`() {
        val price = validator.parsePrice("123.45")
        
        assertEquals(123.45, price!!, 0.001)
    }
    
    @Test
    fun `parsePrice handles integer input correctly`() {
        val price = validator.parsePrice("100")
        
        assertEquals(100.0, price!!, 0.001)
    }
    
    @Test
    fun `parsePrice handles negative numbers`() {
        val price = validator.parsePrice("-50.0")
        
        assertEquals(-50.0, price!!, 0.001)
    }
}
