package com.software.architecture.ui.payment

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.model.Payment
import com.software.architecture.domain.model.PaymentResult
import com.software.architecture.domain.payment.*
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 2.2 - Strategy Pattern
 * 
 * Pantalla que demuestra el Strategy Pattern
 * con diferentes métodos de pago intercambiables
 */
@Composable
fun PaymentStrategyScreen(
    modifier: Modifier = Modifier
) {
    var selectedMethod by remember { mutableStateOf(0) }
    var amount by remember { mutableStateOf("99.99") }
    var paymentResult by remember { mutableStateOf<PaymentResult?>(null) }
    
    // Datos de tarjeta de crédito
    var cardNumber by remember { mutableStateOf("1234567890123456") }
    var cardHolder by remember { mutableStateOf("John Doe") }
    var expiryDate by remember { mutableStateOf("12/25") }
    var cvv by remember { mutableStateOf("123") }
    
    // Datos de PayPal
    var paypalEmail by remember { mutableStateOf("user@example.com") }
    var paypalPassword by remember { mutableStateOf("password") }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Payment Strategy Demo",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Amount
        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Amount (USD)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        // Payment Method Selection
        Text("Select Payment Method", style = MaterialTheme.typography.titleMedium)
        
        Column {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedMethod == 0,
                    onClick = { selectedMethod = 0 }
                )
                Text("Credit Card (2.9% fee)")
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedMethod == 1,
                    onClick = { selectedMethod = 1 }
                )
                Text("PayPal (3.5% fee)")
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedMethod == 2,
                    onClick = { selectedMethod = 2 }
                )
                Text("Cash on Delivery (No fee)")
            }
        }
        
        HorizontalDivider()
        
        // Method-specific fields
        when (selectedMethod) {
            0 -> {
                Text("Credit Card Details", style = MaterialTheme.typography.titleSmall)
                OutlinedTextField(
                    value = cardNumber,
                    onValueChange = { cardNumber = it },
                    label = { Text("Card Number") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = cardHolder,
                    onValueChange = { cardHolder = it },
                    label = { Text("Card Holder") },
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = expiryDate,
                        onValueChange = { expiryDate = it },
                        label = { Text("Expiry") },
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = cvv,
                        onValueChange = { cvv = it },
                        label = { Text("CVV") },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            1 -> {
                Text("PayPal Details", style = MaterialTheme.typography.titleSmall)
                OutlinedTextField(
                    value = paypalEmail,
                    onValueChange = { paypalEmail = it },
                    label = { Text("PayPal Email") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = paypalPassword,
                    onValueChange = { paypalPassword = it },
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
            2 -> {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Text(
                        text = "No additional details required. Pay when you receive your order.",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
        
        // Process Payment Button
        Button(
            onClick = {
                val paymentAmount = amount.toDoubleOrNull() ?: 0.0
                val payment = Payment(paymentAmount, "USD", "Order payment")
                
                // ✅ Strategy Pattern en acción
                val strategy: PaymentStrategy = when (selectedMethod) {
                    0 -> CreditCardPaymentStrategy(cardNumber, cardHolder, expiryDate, cvv)
                    1 -> PayPalPaymentStrategy(paypalEmail, paypalPassword)
                    2 -> CashOnDeliveryPaymentStrategy()
                    else -> CashOnDeliveryPaymentStrategy()
                }
                
                val processor = PaymentProcessor(strategy)
                paymentResult = processor.processPayment(payment)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Process Payment")
        }
        
        // Payment Result
        paymentResult?.let { result ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = if (result.success) 
                        MaterialTheme.colorScheme.primaryContainer 
                    else 
                        MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (result.success) "✅ Success" else "❌ Failed",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Message: ${result.message}")
                    result.transactionId?.let {
                        Text("Transaction ID: $it")
                    }
                    if (result.processingFee > 0) {
                        Text("Processing Fee: $${String.format("%.2f", result.processingFee)}")
                    }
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
                    text = "📚 FASE 2.2 - Strategy Pattern",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Cada método de pago es una estrategia intercambiable. El PaymentProcessor puede usar cualquier estrategia sin conocer sus detalles.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaymentStrategyScreenPreview() {
    SoftwarearchitectureTheme {
        PaymentStrategyScreen()
    }
}
