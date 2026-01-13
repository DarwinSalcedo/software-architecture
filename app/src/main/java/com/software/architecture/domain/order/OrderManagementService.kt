package com.software.architecture.domain.order

import com.software.architecture.domain.model.OrderStatus

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * Servicio de Gestión de Órdenes que implementa actualización
 * 
 * ✅ ISP: Solo implementa OrderUpdater
 * ✅ No necesita métodos de lectura, tracking, notificaciones, etc.
 */
class OrderManagementService(
    private val repository: OrderRepository
) : OrderUpdater {
    
    override fun updateOrderStatus(orderId: String, newStatus: OrderStatus) {
        val order = repository.getOrder(orderId)
            ?: throw IllegalArgumentException("Order not found: $orderId")
        
        // Validar transición de estado
        validateStatusTransition(order.status, newStatus)
        
        // Actualizar orden
        val updatedOrder = order.copy(status = newStatus)
        repository.addOrder(updatedOrder)
    }
    
    override fun cancelOrder(orderId: String) {
        updateOrderStatus(orderId, OrderStatus.CANCELLED)
    }
    
    private fun validateStatusTransition(current: OrderStatus, new: OrderStatus) {
        // Lógica de validación de transiciones
        when (current) {
            OrderStatus.PENDING -> require(new in listOf(OrderStatus.CONFIRMED, OrderStatus.CANCELLED))
            OrderStatus.CONFIRMED -> require(new in listOf(OrderStatus.SHIPPED, OrderStatus.CANCELLED))
            OrderStatus.SHIPPED -> require(new == OrderStatus.DELIVERED)
            OrderStatus.DELIVERED -> throw IllegalStateException("Cannot change status of delivered order")
            OrderStatus.CANCELLED -> throw IllegalStateException("Cannot change status of cancelled order")
        }
    }
}
