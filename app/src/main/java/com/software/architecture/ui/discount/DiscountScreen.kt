package com.software.architecture.ui.discount

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.discount.*
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 1.2 - Open/Closed Principle (OCP)
 * 
 * Esta UI demuestra cómo usar las estrategias de descuento
 * ✅ Puede trabajar con cualquier DiscountStrategy sin modificarse
 */
@Composable
fun DiscountScreen(
    modifier: Modifier = Modifier
) {
    var productPrice by remember { mutableStateOf("100.0") }
    var selectedStrategyIndex by remember { mutableStateOf(0) }
    
    // ✅ Lista de estrategias disponibles
    // Agregar una nueva estrategia aquí NO modifica el código existente
    val discountStrategies = remember {
        listOf(
            NoDiscountStrategy(),
            PercentageDiscountStrategy(10.0),
            PercentageDiscountStrategy(25.0),
            FixedAmountDiscountStrategy(50.0),
            BuyXGetYDiscountStrategy(buyQuantity = 2, getQuantity = 1, unitPrice = 100.0)
        )
    }
    
    val currentStrategy = discountStrategies[selectedStrategyIndex]
    val calculator = remember(currentStrategy) { PriceCalculator(currentStrategy) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Discount Calculator",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Campo de precio
        OutlinedTextField(
            value = productPrice,
            onValueChange = { productPrice = it },
            label = { Text("Product Price") },
            modifier = Modifier.fillMaxWidth()
        )
        
        // Selector de descuento
        Text(
            text = "Select Discount Type:",
            style = MaterialTheme.typography.titleMedium
        )
        
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(discountStrategies.indices.toList()) { index ->
                val strategy = discountStrategies[index]
                DiscountOptionCard(
                    strategy = strategy,
                    isSelected = index == selectedStrategyIndex,
                    onClick = { selectedStrategyIndex = index }
                )
            }
        }
        
        // Resultados
        val price = productPrice.toDoubleOrNull() ?: 0.0
        if (price > 0) {
            ResultCard(
                originalPrice = price,
                calculator = calculator
            )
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
                    text = "📚 FASE 1.2 - OCP",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Agregar nuevos descuentos no requiere modificar código existente. Solo crea una nueva DiscountStrategy.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun DiscountOptionCard(
    strategy: DiscountStrategy,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = strategy.getDiscountName(),
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = strategy.getDescription(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ResultCard(
    originalPrice: Double,
    calculator: PriceCalculator
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Price Breakdown",
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Original Price:")
                Text("$${String.format("%.2f", originalPrice)}")
            }
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Discount:")
                Text(
                    text = "-$${String.format("%.2f", calculator.getDiscountAmount(originalPrice))}",
                    color = MaterialTheme.colorScheme.error
                )
            }
            
            Divider(modifier = Modifier.padding(vertical = 8.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Final Price:",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "$${String.format("%.2f", calculator.calculateFinalPrice(originalPrice))}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DiscountScreenPreview() {
    SoftwarearchitectureTheme {
        DiscountScreen()
    }
}
