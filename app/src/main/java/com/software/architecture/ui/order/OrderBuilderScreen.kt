package com.software.architecture.ui.order

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.builder.OrderBuilder
import com.software.architecture.domain.model.*
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 2.1 - Builder Pattern
 * 
 * Pantalla que demuestra el uso del Builder Pattern
 * para crear órdenes complejas de forma fluida
 */
@Composable
fun OrderBuilderScreen(
    modifier: Modifier = Modifier
) {
    var customerName by remember { mutableStateOf("John Doe") }
    var customerEmail by remember { mutableStateOf("john@example.com") }
    var productName by remember { mutableStateOf("Laptop") }
    var quantity by remember { mutableStateOf("1") }
    var price by remember { mutableStateOf("999.99") }
    var giftWrap by remember { mutableStateOf(false) }
    var expressShipping by remember { mutableStateOf(false) }
    var discountCode by remember { mutableStateOf("") }
    var builtOrder by remember { mutableStateOf<Order?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Order Builder Demo",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Customer Info
        Text("Customer Information", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = customerEmail,
            onValueChange = { customerEmail = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Divider()
        
        // Product Info
        Text("Product", style = MaterialTheme.typography.titleMedium)
        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = quantity,
                onValueChange = { quantity = it },
                label = { Text("Quantity") },
                modifier = Modifier.weight(1f)
            )
            OutlinedTextField(
                value = price,
                onValueChange = { price = it },
                label = { Text("Price") },
                modifier = Modifier.weight(1f)
            )
        }
        
        Divider()
        
        // Options
        Text("Options", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Gift Wrap (+$5)")
            Switch(checked = giftWrap, onCheckedChange = { giftWrap = it })
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Express Shipping (+$20)")
            Switch(checked = expressShipping, onCheckedChange = { expressShipping = it })
        }
        OutlinedTextField(
            value = discountCode,
            onValueChange = { discountCode = it },
            label = { Text("Discount Code (10% off)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        // Build Button
        Button(
            onClick = {
                try {
                    // ✅ Usando el Builder Pattern
                    val order = OrderBuilder()
                        .setCustomer("CUST-123", customerName, customerEmail)
                        .addItem(
                            "PROD-1",
                            productName,
                            quantity.toIntOrNull() ?: 1,
                            price.toDoubleOrNull() ?: 0.0
                        )
                        .setShippingAddress(
                            Address(
                                "123 Main St",
                                "New York",
                                "NY",
                                "10001",
                                "USA"
                            )
                        )
                        .setPaymentMethod(PaymentMethod.CREDIT_CARD)
                        .apply {
                            if (giftWrap) enableGiftWrap()
                            if (expressShipping) enableExpressShipping()
                            if (discountCode.isNotBlank()) applyDiscountCode(discountCode)
                        }
                        .build()
                    
                    builtOrder = order
                    errorMessage = null
                } catch (e: Exception) {
                    errorMessage = e.message
                    builtOrder = null
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Build Order")
        }
        
        // Error Message
        errorMessage?.let { error ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = "Error: $error",
                    modifier = Modifier.padding(12.dp),
                    color = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
        
        // Built Order
        builtOrder?.let { order ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Order Created!",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("ID: ${order.id}")
                    Text("Customer: ${order.customerName}")
                    Text("Items: ${order.items.size}")
                    Text("Gift Wrap: ${if (order.giftWrap) "Yes" else "No"}")
                    Text("Express: ${if (order.expressShipping) "Yes" else "No"}")
                    Text("Discount: ${order.discountCode ?: "None"}")
                    Text(
                        text = "Total: $${String.format("%.2f", order.totalAmount)}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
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
                    text = "📚 FASE 2.1 - Builder Pattern",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "El Builder permite crear objetos complejos paso a paso con una API fluida y legible.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OrderBuilderScreenPreview() {
    SoftwarearchitectureTheme {
        OrderBuilderScreen()
    }
}
