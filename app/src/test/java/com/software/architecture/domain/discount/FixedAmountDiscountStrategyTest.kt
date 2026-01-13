package com.software.architecture.domain.discount

import org.junit.Test
import org.junit.Assert.*

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Tests para FixedAmountDiscountStrategy
 */
class FixedAmountDiscountStrategyTest {
    
    @Test
    fun `calculateDiscount returns fixed amount`() {
        val strategy = FixedAmountDiscountStrategy(50.0)
        val discount = strategy.calculateDiscount(100.0)
        
        assertEquals(50.0, discount, 0.01)
    }
    
    @Test
    fun `calculateDiscount does not exceed price`() {
        val strategy = FixedAmountDiscountStrategy(150.0)
        val discount = strategy.calculateDiscount(100.0)
        
        // El descuento no puede ser mayor al precio
        assertEquals(100.0, discount, 0.01)
    }
    
    @Test
    fun `calculateDiscount with zero amount`() {
        val strategy = FixedAmountDiscountStrategy(0.0)
        val discount = strategy.calculateDiscount(100.0)
        
        assertEquals(0.0, discount, 0.01)
    }
    
    @Test(expected = IllegalArgumentException::class)
    fun `constructor throws exception for negative amount`() {
        FixedAmountDiscountStrategy(-10.0)
    }
    
    @Test
    fun `getDiscountName returns correct name`() {
        val strategy = FixedAmountDiscountStrategy(25.0)
        
        assertEquals("Fixed Amount Discount", strategy.getDiscountName())
    }
    
    @Test
    fun `getDescription returns formatted amount`() {
        val strategy = FixedAmountDiscountStrategy(75.0)
        
        assertEquals("$75 off", strategy.getDescription())
    }
}
