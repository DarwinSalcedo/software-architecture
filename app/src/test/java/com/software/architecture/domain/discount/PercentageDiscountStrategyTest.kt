package com.software.architecture.domain.discount

import org.junit.Test
import org.junit.Assert.*

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Tests para PercentageDiscountStrategy
 * ✅ Cada estrategia es testeable independientemente
 */
class PercentageDiscountStrategyTest {
    
    @Test
    fun `calculateDiscount returns correct percentage discount`() {
        val strategy = PercentageDiscountStrategy(10.0)
        val discount = strategy.calculateDiscount(100.0)
        
        assertEquals(10.0, discount, 0.01)
    }
    
    @Test
    fun `calculateDiscount with 25 percent`() {
        val strategy = PercentageDiscountStrategy(25.0)
        val discount = strategy.calculateDiscount(200.0)
        
        assertEquals(50.0, discount, 0.01)
    }
    
    @Test
    fun `calculateDiscount with 0 percent returns zero`() {
        val strategy = PercentageDiscountStrategy(0.0)
        val discount = strategy.calculateDiscount(100.0)
        
        assertEquals(0.0, discount, 0.01)
    }
    
    @Test
    fun `calculateDiscount with 100 percent returns full price`() {
        val strategy = PercentageDiscountStrategy(100.0)
        val discount = strategy.calculateDiscount(150.0)
        
        assertEquals(150.0, discount, 0.01)
    }
    
    @Test(expected = IllegalArgumentException::class)
    fun `constructor throws exception for negative percentage`() {
        PercentageDiscountStrategy(-10.0)
    }
    
    @Test(expected = IllegalArgumentException::class)
    fun `constructor throws exception for percentage over 100`() {
        PercentageDiscountStrategy(101.0)
    }
    
    @Test
    fun `getDiscountName returns correct name`() {
        val strategy = PercentageDiscountStrategy(15.0)
        
        assertEquals("Percentage Discount", strategy.getDiscountName())
    }
    
    @Test
    fun `getDescription returns formatted percentage`() {
        val strategy = PercentageDiscountStrategy(20.0)
        
        assertEquals("20% off", strategy.getDescription())
    }
}
