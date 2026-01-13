package com.software.architecture.ui.factory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.factory.ProductFactory
import com.software.architecture.domain.model.Product
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 2.3 - Factory Pattern
 * 
 * Pantalla que demuestra el Factory Pattern
 * para crear diferentes tipos de productos
 */
@Composable
fun ProductFactoryScreen(
    modifier: Modifier = Modifier
) {
    var selectedType by remember { mutableStateOf(0) }
    var productName by remember { mutableStateOf("Sample Product") }
    var productPrice by remember { mutableStateOf("99.99") }
    var productDescription by remember { mutableStateOf("A great product") }
    var createdProduct by remember { mutableStateOf<Product?>(null) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Product Factory Demo",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Product Type Selection
        Text("Select Product Type", style = MaterialTheme.typography.titleMedium)
        
        Column {
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedType == 0,
                    onClick = { selectedType = 0 }
                )
                Text("Physical Product (requires shipping)")
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedType == 1,
                    onClick = { selectedType = 1 }
                )
                Text("Digital Product (instant download)")
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedType == 2,
                    onClick = { selectedType = 2 }
                )
                Text("Service (requires appointment)")
            }
        }
        
        HorizontalDivider()
        
        // Product Details
        Text("Product Details", style = MaterialTheme.typography.titleMedium)
        
        OutlinedTextField(
            value = productName,
            onValueChange = { productName = it },
            label = { Text("Product Name") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = productPrice,
            onValueChange = { productPrice = it },
            label = { Text("Price (USD)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        OutlinedTextField(
            value = productDescription,
            onValueChange = { productDescription = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 2
        )
        
        // Create Product Button
        Button(
            onClick = {
                val price = productPrice.toDoubleOrNull() ?: 0.0
                
                // ✅ Factory Pattern en acción
                val factoryType = when (selectedType) {
                    0 -> "PHYSICAL"
                    1 -> "DIGITAL"
                    2 -> "SERVICE"
                    else -> "PHYSICAL"
                }
                
                val factory = ProductFactory.getFactory(factoryType)
                createdProduct = factory.createProduct(
                    name = productName,
                    price = price,
                    description = productDescription
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Create Product")
        }
        
        // Created Product Display
        createdProduct?.let { product ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "✅ Product Created!",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text("ID: ${product.id}", style = MaterialTheme.typography.bodySmall)
                    Text("Name: ${product.name}")
                    Text("Price: $${product.price}")
                    Text("Description: ${product.description}")
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Type-specific details
                    when (product) {
                        is Product.PhysicalProduct -> {
                            Text(
                                text = "📦 Physical Product",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text("Weight: ${product.weight} kg")
                            Text("Dimensions: ${product.dimensions}")
                            Text("Requires Shipping: ${if (product.requiresShipping) "Yes" else "No"}")
                        }
                        is Product.DigitalProduct -> {
                            Text(
                                text = "💾 Digital Product",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text("Download URL: ${product.downloadUrl}")
                            Text("File Size: ${product.fileSize}")
                            Text("Format: ${product.format}")
                        }
                        is Product.ServiceProduct -> {
                            Text(
                                text = "🛠️ Service",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text("Duration: ${product.duration}")
                            Text("Location: ${product.location}")
                            Text("Requires Appointment: ${if (product.requiresAppointment) "Yes" else "No"}")
                        }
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
                    text = "📚 FASE 2.3 - Factory Pattern",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "El Factory Pattern encapsula la lógica de creación de objetos. Cada factory genera automáticamente los atributos específicos del tipo de producto.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductFactoryScreenPreview() {
    SoftwarearchitectureTheme {
        ProductFactoryScreen()
    }
}
