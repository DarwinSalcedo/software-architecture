package com.software.architecture.domain.builder

import com.software.architecture.domain.model.*

/**
 * FASE 2.1 - Builder Pattern
 * 
 * ❌ PROBLEMA SIN BUILDER:
 * 
 * val order = Order(
 *     id = "ORD-001",
 *     customerId = "CUST-123",
 *     customerName = "John Doe",
 *     customerEmail = "john@example.com",
 *     items = listOf(...),
 *     shippingAddress = Address(...),
 *     billingAddress = null,  // ¿Cuál era este parámetro?
 *     paymentMethod = PaymentMethod.CREDIT_CARD,
 *     discountCode = null,
 *     notes = null,
 *     giftWrap = false,
 *     expressShipping = false,
 *     totalAmount = 0.0
 * )
 * 
 * Problemas:
 * - Difícil de leer
 * - Fácil equivocarse en el orden de parámetros
 * - No se sabe qué campos son obligatorios
 * 
 * ✅ SOLUCIÓN CON BUILDER:
 * 
 * val order = OrderBuilder()
 *     .setCustomer("CUST-123", "John Doe", "john@example.com")
 *     .addItem("PROD-1", "Laptop", 1, 999.99)
 *     .setShippingAddress(address)
 *     .setPaymentMethod(PaymentMethod.CREDIT_CARD)
 *     .enableGiftWrap()
 *     .build()
 * 
 * Ventajas:
 * - Legible y fluido
 * - Solo especificas lo que necesitas
 * - Validación en build()
 */
class OrderBuilder {
    
    private var id: String = generateOrderId()
    private var customerId: String? = null
    private var customerName: String? = null
    private var customerEmail: String? = null
    private val items: MutableList<OrderItem> = mutableListOf()
    private var shippingAddress: Address? = null
    private var billingAddress: Address? = null
    private var paymentMethod: PaymentMethod? = null
    private var discountCode: String? = null
    private var notes: String? = null
    private var giftWrap: Boolean = false
    private var expressShipping: Boolean = false
    
    /**
     * Establece información del cliente
     */
    fun setCustomer(id: String, name: String, email: String): OrderBuilder {
        this.customerId = id
        this.customerName = name
        this.customerEmail = email
        return this
    }
    
    /**
     * Agrega un item a la orden
     */
    fun addItem(productId: String, productName: String, quantity: Int, unitPrice: Double): OrderBuilder {
        items.add(OrderItem(productId, productName, quantity, unitPrice))
        return this
    }
    
    /**
     * Agrega múltiples items
     */
    fun addItems(vararg orderItems: OrderItem): OrderBuilder {
        items.addAll(orderItems)
        return this
    }
    
    /**
     * Establece dirección de envío
     */
    fun setShippingAddress(address: Address): OrderBuilder {
        this.shippingAddress = address
        return this
    }
    
    /**
     * Establece dirección de facturación
     * Si no se especifica, usa la dirección de envío
     */
    fun setBillingAddress(address: Address): OrderBuilder {
        this.billingAddress = address
        return this
    }
    
    /**
     * Establece método de pago
     */
    fun setPaymentMethod(method: PaymentMethod): OrderBuilder {
        this.paymentMethod = method
        return this
    }
    
    /**
     * Aplica código de descuento
     */
    fun applyDiscountCode(code: String): OrderBuilder {
        this.discountCode = code
        return this
    }
    
    /**
     * Agrega notas especiales
     */
    fun addNotes(notes: String): OrderBuilder {
        this.notes = notes
        return this
    }
    
    /**
     * Habilita envoltorio de regalo
     */
    fun enableGiftWrap(): OrderBuilder {
        this.giftWrap = true
        return this
    }
    
    /**
     * Habilita envío express
     */
    fun enableExpressShipping(): OrderBuilder {
        this.expressShipping = true
        return this
    }
    
    /**
     * Construye la orden final
     * ✅ Valida que todos los campos obligatorios estén presentes
     */
    fun build(): Order {
        // Validaciones
        require(customerId != null) { "Customer ID is required" }
        require(customerName != null) { "Customer name is required" }
        require(customerEmail != null) { "Customer email is required" }
        require(items.isNotEmpty()) { "Order must have at least one item" }
        require(shippingAddress != null) { "Shipping address is required" }
        require(paymentMethod != null) { "Payment method is required" }
        
        // Calcular total
        val subtotal = items.sumOf { it.totalPrice }
        val shippingCost = if (expressShipping) 20.0 else 10.0
        val giftWrapCost = if (giftWrap) 5.0 else 0.0
        val discount = if (discountCode != null) subtotal * 0.1 else 0.0
        val total = subtotal + shippingCost + giftWrapCost - discount
        
        return Order(
            id = id,
            customerId = customerId!!,
            customerName = customerName!!,
            customerEmail = customerEmail!!,
            items = items.toList(),
            shippingAddress = shippingAddress!!,
            billingAddress = billingAddress,
            paymentMethod = paymentMethod!!,
            discountCode = discountCode,
            notes = notes,
            giftWrap = giftWrap,
            expressShipping = expressShipping,
            totalAmount = total
        )
    }
    
    private fun generateOrderId(): String {
        return "ORD-${System.currentTimeMillis()}"
    }
}
