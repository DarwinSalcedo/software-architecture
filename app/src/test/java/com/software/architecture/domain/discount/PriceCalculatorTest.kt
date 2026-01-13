package com.software.architecture.domain.discount

import org.junit.Test
import org.junit.Assert.*

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Tests para PriceCalculator
 * ✅ Demuestra que PriceCalculator funciona con CUALQUIER estrategia
 */
class PriceCalculatorTest {
    
    @Test
    fun `calculateFinalPrice with no discount`() {
        val calculator = PriceCalculator(NoDiscountStrategy())
        val finalPrice = calculator.calculateFinalPrice(100.0)
        
        assertEquals(100.0, finalPrice, 0.01)
    }
    
    @Test
    fun `calculateFinalPrice with percentage discount`() {
        val calculator = PriceCalculator(PercentageDiscountStrategy(20.0))
        val finalPrice = calculator.calculateFinalPrice(100.0)
        
        assertEquals(80.0, finalPrice, 0.01)
    }
    
    @Test
    fun `calculateFinalPrice with fixed amount discount`() {
        val calculator = PriceCalculator(FixedAmountDiscountStrategy(30.0))
        val finalPrice = calculator.calculateFinalPrice(100.0)
        
        assertEquals(70.0, finalPrice, 0.01)
    }
    
    @Test
    fun `getDiscountAmount returns correct amount`() {
        val calculator = PriceCalculator(PercentageDiscountStrategy(15.0))
        val discount = calculator.getDiscountAmount(200.0)
        
        assertEquals(30.0, discount, 0.01)
    }
    
    @Test
    fun `getDiscountInfo returns strategy information`() {
        val calculator = PriceCalculator(PercentageDiscountStrategy(10.0))
        val info = calculator.getDiscountInfo()
        
        assertTrue(info.contains("Percentage Discount"))
        assertTrue(info.contains("10% off"))
    }
    
    @Test
    fun `withDiscount creates new calculator with different strategy`() {
        val calculator1 = PriceCalculator(NoDiscountStrategy())
        val calculator2 = calculator1.withDiscount(PercentageDiscountStrategy(25.0))
        
        val price1 = calculator1.calculateFinalPrice(100.0)
        val price2 = calculator2.calculateFinalPrice(100.0)
        
        assertEquals(100.0, price1, 0.01)
        assertEquals(75.0, price2, 0.01)
    }
    
    @Test(expected = IllegalArgumentException::class)
    fun `calculateFinalPrice throws exception for negative price`() {
        val calculator = PriceCalculator()
        calculator.calculateFinalPrice(-10.0)
    }
    
    @Test
    fun `default constructor uses NoDiscountStrategy`() {
        val calculator = PriceCalculator()
        val finalPrice = calculator.calculateFinalPrice(100.0)
        
        assertEquals(100.0, finalPrice, 0.01)
    }
}
