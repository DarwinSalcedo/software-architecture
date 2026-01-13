package com.software.architecture.domain.order

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * Servicio de Notificaciones que implementa SOLO notificaciones
 * 
 * ✅ ISP: Solo implementa OrderNotifier
 * ✅ No necesita métodos de creación, actualización, tracking, etc.
 */
class NotificationService(
    private val repository: OrderRepository
) : OrderNotifier {
    
    override fun sendOrderConfirmation(orderId: String) {
        val order = repository.getOrder(orderId)
            ?: throw IllegalArgumentException("Order not found: $orderId")
        
        // Simular envío de email
        println("📧 Sending order confirmation to ${order.customerEmail}")
        println("   Order ID: ${order.id}")
        println("   Total: $${order.totalAmount}")
    }
    
    override fun sendShippingNotification(orderId: String) {
        val order = repository.getOrder(orderId)
            ?: throw IllegalArgumentException("Order not found: $orderId")
        
        println("📦 Sending shipping notification to ${order.customerEmail}")
        println("   Order ID: ${order.id} is on its way!")
    }
    
    override fun sendDeliveryNotification(orderId: String) {
        val order = repository.getOrder(orderId)
            ?: throw IllegalArgumentException("Order not found: $orderId")
        
        println("✅ Sending delivery notification to ${order.customerEmail}")
        println("   Order ID: ${order.id} has been delivered!")
    }
}
