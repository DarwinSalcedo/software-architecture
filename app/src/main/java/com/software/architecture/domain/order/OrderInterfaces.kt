package com.software.architecture.domain.order

import com.software.architecture.domain.model.Order

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * ❌ ANTES: Interfaz GRANDE que fuerza a implementar métodos innecesarios
 * 
 * interface OrderManager {
 *     fun createOrder(order: Order)
 *     fun updateOrder(order: Order)
 *     fun cancelOrder(orderId: String)
 *     fun getOrder(orderId: String): Order?
 *     fun trackShipment(orderId: String): String
 *     fun sendNotification(orderId: String, message: String)
 *     fun generateInvoice(orderId: String): ByteArray
 *     fun processRefund(orderId: String, amount: Double)
 * }
 * 
 * Problema: Una clase que solo necesita LEER órdenes debe implementar
 * métodos de creación, cancelación, notificaciones, etc.
 */

/**
 * ✅ DESPUÉS: Interfaces SEGREGADAS por responsabilidad
 * 
 * Principio ISP:
 * "Los clientes no deberían verse obligados a depender de interfaces
 * que no utilizan"
 */

/**
 * Interfaz para LEER órdenes
 * Clases que solo consultan órdenes implementan solo esto
 */
interface OrderReader {
    fun getOrder(orderId: String): Order?
    fun getAllOrders(): List<Order>
}

/**
 * Interfaz para CREAR órdenes
 * Solo el servicio de checkout necesita esto
 */
interface OrderCreator {
    fun createOrder(order: Order): String
}

/**
 * Interfaz para ACTUALIZAR órdenes
 * Solo el sistema de gestión de órdenes necesita esto
 */
interface OrderUpdater {
    fun updateOrderStatus(orderId: String, newStatus: com.software.architecture.domain.model.OrderStatus)
    fun cancelOrder(orderId: String)
}

/**
 * Interfaz para TRACKING de envíos
 * Solo el sistema de logística necesita esto
 */
interface OrderTracker {
    fun trackShipment(orderId: String): String
    fun updateShippingInfo(orderId: String, trackingNumber: String)
}

/**
 * Interfaz para NOTIFICACIONES
 * Solo el servicio de notificaciones necesita esto
 */
interface OrderNotifier {
    fun sendOrderConfirmation(orderId: String)
    fun sendShippingNotification(orderId: String)
    fun sendDeliveryNotification(orderId: String)
}

/**
 * Interfaz para FACTURACIÓN
 * Solo el sistema de contabilidad necesita esto
 */
interface OrderBilling {
    fun generateInvoice(orderId: String): ByteArray
    fun processRefund(orderId: String, amount: Double)
}
