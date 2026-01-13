package com.software.architecture.domain.formatting

import org.junit.Before
import org.junit.Test
import org.junit.Assert.*
import java.util.Locale

/**
 * FASE 1.1 - Single Responsibility Principle (SRP)
 * 
 * ✅ Tests unitarios puros sin dependencias de Android
 * ✅ Rápidos de ejecutar (no requieren emulador)
 * ✅ Fáciles de mantener
 */
class PriceFormatterTest {
    
    private lateinit var formatter: PriceFormatter
    
    @Before
    fun setup() {
        formatter = PriceFormatter()
    }
    
    // ========== Tests para format() ==========
    
    @Test
    fun `format adds comma separator for prices over 1000`() {
        val result = formatter.format(1234.56)
        
        assertEquals("$1,234.56", result)
    }
    
    @Test
    fun `format adds comma separator for large prices`() {
        val result = formatter.format(999999.99)
        
        assertEquals("$999,999.99", result)
    }
    
    @Test
    fun `format does not add comma for prices under 1000`() {
        val result = formatter.format(99.99)
        
        assertEquals("$99.99", result)
    }
    
    @Test
    fun `format handles exactly 1000 with comma`() {
        val result = formatter.format(1000.00)
        
        assertEquals("$1,000.00", result)
    }
    
    @Test
    fun `format handles zero price`() {
        val result = formatter.format(0.0)
        
        assertEquals("$0.00", result)
    }
    
    @Test
    fun `format supports custom currency symbol`() {
        val result = formatter.format(50.0, "€")
        
        assertEquals("€50.00", result)
    }
    
    @Test
    fun `format supports custom currency symbol with large amount`() {
        val result = formatter.format(5000.0, "£")
        
        assertEquals("£5,000.00", result)
    }
    
    @Test
    fun `format always shows two decimal places`() {
        val result = formatter.format(10.0)
        
        assertEquals("$10.00", result)
    }
    
    // ========== Tests para formatWithCurrency() ==========
    
    @Test
    fun `formatWithCurrency uses US locale by default`() {
        val result = formatter.formatWithCurrency(1234.56)
        
        // US format: $1,234.56
        assertTrue(result.contains("1,234.56") || result.contains("1234.56"))
    }
    
    @Test
    fun `formatWithCurrency supports different locales`() {
        val resultUS = formatter.formatWithCurrency(1234.56, Locale.US)
        val resultFrance = formatter.formatWithCurrency(1234.56, Locale.FRANCE)
        
        // Diferentes locales producen diferentes formatos
        assertNotEquals(resultUS, resultFrance)
    }
    
    @Test
    fun `formatWithCurrency handles zero`() {
        val result = formatter.formatWithCurrency(0.0)
        
        assertTrue(result.contains("0"))
    }
}
