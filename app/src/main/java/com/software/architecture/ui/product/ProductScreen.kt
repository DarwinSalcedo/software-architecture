package com.software.architecture.ui.product

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.formatting.PriceFormatter
import com.software.architecture.domain.validation.ProductValidator
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 1.1 - Single Responsibility Principle (SRP)
 * 
 * ❌ ANTES: Esta pantalla tendría toda la lógica de validación y formateo mezclada
 * ✅ DESPUÉS: Solo se encarga de COORDINAR la UI, delegando responsabilidades
 * 
 * Responsabilidades:
 * - ProductValidator: Validar datos
 * - PriceFormatter: Formatear precios
 * - ProductScreen: Coordinar UI y mostrar resultados
 */
@Composable
fun ProductScreen(
    modifier: Modifier = Modifier,
    // ✅ Dependencias inyectadas (preparado para Hilt DI)
    validator: ProductValidator = remember { ProductValidator() },
    priceFormatter: PriceFormatter = remember { PriceFormatter() }
) {
    var productName by remember { mutableStateOf("") }
    var productPrice by remember { mutableStateOf("") }
    var nameError by remember { mutableStateOf<String?>(null) }
    var priceError by remember { mutableStateOf<String?>(null) }
    var confirmationMessage by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Add Product to Cart",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Campo: Nombre del producto
        OutlinedTextField(
            value = productName,
            onValueChange = { 
                productName = it
                nameError = null // Limpiar error al escribir
            },
            label = { Text("Product Name") },
            isError = nameError != null,
            supportingText = nameError?.let { { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        
        // Campo: Precio del producto
        OutlinedTextField(
            value = productPrice,
            onValueChange = { 
                productPrice = it
                priceError = null // Limpiar error al escribir
            },
            label = { Text("Price") },
            isError = priceError != null,
            supportingText = priceError?.let { { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        
        // Botón: Agregar al carrito
        Button(
            onClick = {
                // ✅ Delegar validación a ProductValidator
                val nameValidation = validator.validateName(productName)
                val priceValidation = validator.validatePrice(productPrice)
                
                when (nameValidation) {
                    is ProductValidator.ValidationResult.Success -> nameError = null
                    is ProductValidator.ValidationResult.Error -> {
                        nameError = nameValidation.message
                        return@Button
                    }
                }
                
                when (priceValidation) {
                    is ProductValidator.ValidationResult.Success -> priceError = null
                    is ProductValidator.ValidationResult.Error -> {
                        priceError = priceValidation.message
                        return@Button
                    }
                }
                
                // ✅ Delegar formateo a PriceFormatter
                val price = validator.parsePrice(productPrice)!!
                val formattedPrice = priceFormatter.format(price)
                
                // ✅ Actualizar UI (única responsabilidad de este Composable)
                confirmationMessage = "✅ Added: $productName - $formattedPrice"
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add to Cart")
        }
        
        // Mensaje de confirmación
        confirmationMessage?.let { message ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Información educativa
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "📚 FASE 1.1 - SRP",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Esta pantalla solo coordina la UI. La validación y formateo están en clases separadas.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductScreenPreview() {
    SoftwarearchitectureTheme {
        ProductScreen()
    }
}
