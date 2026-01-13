package com.software.architecture.ui.order

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.model.*
import com.software.architecture.domain.order.*
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 1.4 - Interface Segregation Principle (ISP)
 * 
 * Pantalla que demuestra ISP usando servicios con interfaces segregadas
 * 
 * ✅ Cada servicio implementa SOLO las interfaces que necesita
 * ✅ No hay dependencias innecesarias
 */
@Composable
fun OrderManagementScreen(
    modifier: Modifier = Modifier
) {
    // ✅ ISP: Cada servicio tiene solo las capacidades que necesita
    val repository = remember { OrderRepository() }
    val checkoutService = remember { CheckoutService(repository) }
    val managementService = remember { OrderManagementService(repository) }
    val notificationService = remember { NotificationService(repository) }
    
    var orders by remember { mutableStateOf(repository.getAllOrders()) }
    var message by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Order Management",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Mensaje de feedback
        message?.let { msg ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Text(
                    text = msg,
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        
        // Botón para crear orden de ejemplo
        Button(
            onClick = {
                val newOrder = Order(
                    id = "ORD-${System.currentTimeMillis()}",
                    customerId = "CUST-${(100..999).random()}",
                    customerEmail = "customer${(1..100).random()}@example.com",
                    items = listOf(
                        OrderItem("PROD-1", "Product ${(1..10).random()}", 1, 99.99)
                    ),
                    totalAmount = 99.99,
                    status = OrderStatus.PENDING,
                    shippingAddress = "Address ${(1..100).random()}"
                )
                
                // ✅ CheckoutService solo puede CREAR órdenes
                checkoutService.createOrder(newOrder)
                orders = repository.getAllOrders()
                message = "Order created: ${newOrder.id}"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create New Order")
        }
        
        // Lista de órdenes
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(orders) { order ->
                OrderCard(
                    order = order,
                    onConfirm = {
                        // ✅ ManagementService solo puede ACTUALIZAR órdenes
                        managementService.updateOrderStatus(order.id, OrderStatus.CONFIRMED)
                        // ✅ NotificationService solo puede NOTIFICAR
                        notificationService.sendOrderConfirmation(order.id)
                        orders = repository.getAllOrders()
                        message = "Order ${order.id} confirmed"
                    },
                    onShip = {
                        managementService.updateOrderStatus(order.id, OrderStatus.SHIPPED)
                        notificationService.sendShippingNotification(order.id)
                        orders = repository.getAllOrders()
                        message = "Order ${order.id} shipped"
                    },
                    onDeliver = {
                        managementService.updateOrderStatus(order.id, OrderStatus.DELIVERED)
                        notificationService.sendDeliveryNotification(order.id)
                        orders = repository.getAllOrders()
                        message = "Order ${order.id} delivered"
                    },
                    onCancel = {
                        managementService.cancelOrder(order.id)
                        orders = repository.getAllOrders()
                        message = "Order ${order.id} cancelled"
                    }
                )
            }
        }
        
        // Info educativa
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "📚 FASE 1.4 - ISP",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Cada servicio implementa SOLO las interfaces que necesita. CheckoutService solo crea, ManagementService solo actualiza, NotificationService solo notifica.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun OrderCard(
    order: Order,
    onConfirm: () -> Unit,
    onShip: () -> Unit,
    onDeliver: () -> Unit,
    onCancel: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = order.id,
                    style = MaterialTheme.typography.titleMedium
                )
                
                Surface(
                    color = when (order.status) {
                        OrderStatus.PENDING -> MaterialTheme.colorScheme.errorContainer
                        OrderStatus.CONFIRMED -> MaterialTheme.colorScheme.primaryContainer
                        OrderStatus.SHIPPED -> MaterialTheme.colorScheme.tertiaryContainer
                        OrderStatus.DELIVERED -> MaterialTheme.colorScheme.secondaryContainer
                        OrderStatus.CANCELLED -> MaterialTheme.colorScheme.surfaceVariant
                    },
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = order.status.name,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            
            Text(
                text = "Total: $${order.totalAmount}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )
            
            // Botones según el estado
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                when (order.status) {
                    OrderStatus.PENDING -> {
                        Button(onClick = onConfirm, modifier = Modifier.weight(1f)) {
                            Text("Confirm")
                        }
                        OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                            Text("Cancel")
                        }
                    }
                    OrderStatus.CONFIRMED -> {
                        Button(onClick = onShip, modifier = Modifier.weight(1f)) {
                            Text("Ship")
                        }
                        OutlinedButton(onClick = onCancel, modifier = Modifier.weight(1f)) {
                            Text("Cancel")
                        }
                    }
                    OrderStatus.SHIPPED -> {
                        Button(onClick = onDeliver, modifier = Modifier.fillMaxWidth()) {
                            Text("Mark as Delivered")
                        }
                    }
                    else -> {
                        // DELIVERED o CANCELLED - sin acciones
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderManagementScreenPreview() {
    SoftwarearchitectureTheme {
        OrderManagementScreen()
    }
}
