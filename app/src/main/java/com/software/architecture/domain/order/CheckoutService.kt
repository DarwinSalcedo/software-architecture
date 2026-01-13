package com.software.architecture.domain.order

import com.software.architecture.domain.model.Order

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * Servicio de Checkout que implementa SOLO creación de órdenes
 * 
 * ✅ ISP: Solo implementa OrderCreator
 * ✅ No necesita métodos de tracking, notificaciones, facturación, etc.
 */
class CheckoutService(
    private val repository: OrderRepository
) : OrderCreator {
    
    override fun createOrder(order: Order): String {
        // Validar orden
        require(order.items.isNotEmpty()) { "Order must have at least one item" }
        require(order.totalAmount > 0) { "Total amount must be positive" }
        
        // Guardar orden
        repository.addOrder(order)
        
        return order.id
    }
}
