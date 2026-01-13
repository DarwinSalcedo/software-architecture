package com.software.architecture.domain.order

import com.software.architecture.domain.model.Order
import com.software.architecture.domain.model.OrderStatus

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * Repositorio de órdenes que implementa SOLO lectura
 * 
 * ✅ ISP: Solo implementa OrderReader, no se ve forzado a implementar
 * métodos de creación, actualización, notificaciones, etc.
 */
class OrderRepository : OrderReader {
    
    private val orders = mutableMapOf<String, Order>()
    
    init {
        // Datos de ejemplo
        val sampleOrder = Order(
            id = "ORD-001",
            customerId = "CUST-123",
            customerEmail = "customer@example.com",
            items = listOf(
                com.software.architecture.domain.model.OrderItem(
                    productId = "PROD-1",
                    productName = "Laptop",
                    quantity = 1,
                    price = 999.99
                )
            ),
            totalAmount = 999.99,
            status = OrderStatus.PENDING,
            shippingAddress = "123 Main St, City, Country"
        )
        orders[sampleOrder.id] = sampleOrder
    }
    
    override fun getOrder(orderId: String): Order? {
        return orders[orderId]
    }
    
    override fun getAllOrders(): List<Order> {
        return orders.values.toList()
    }
    
    // ✅ Método interno para agregar órdenes (usado por otros servicios)
    internal fun addOrder(order: Order) {
        orders[order.id] = order
    }
}
