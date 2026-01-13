package com.software.architecture.ui.product

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.model.Product
import com.software.architecture.ui.theme.SoftwarearchitectureTheme

/**
 * FASE 1.3 - Liskov Substitution Principle (LSP)
 * 
 * Pantalla que demuestra LSP usando diferentes implementaciones de ProductDisplay
 * 
 * ✅ Todas las implementaciones son INTERCAMBIABLES
 * ✅ El código funciona sin importar qué implementación se use
 * ✅ No hay comportamientos inesperados
 */
@Composable
fun ProductListScreen(
    modifier: Modifier = Modifier
) {
    // Productos de ejemplo
    val products = remember {
        listOf(
            Product.createSample(1).copy(isAvailable = true, stock = 50),
            Product.createSample(2).copy(isAvailable = false, stock = 0),
            Product.createSample(3).copy(isAvailable = true, stock = 25),
            Product.createSample(4).copy(isAvailable = false, stock = 0),
            Product.createSample(5).copy(isAvailable = true, stock = 100)
        )
    }
    
    var selectedProductId by remember { mutableStateOf<String?>(null) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Product Catalog",
            style = MaterialTheme.typography.headlineMedium
        )
        
        // Mensaje de selección
        selectedProductId?.let { id ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Text(
                    text = "Selected: $id",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        
        // Lista de productos con diferentes tipos de cards
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products) { product ->
                // ✅ LSP en acción: Seleccionamos la implementación apropiada
                // pero TODAS son intercambiables
                val productDisplay: ProductDisplay = when {
                    !product.isAvailable -> {
                        // Productos agotados: solo lectura
                        ReadOnlyProductCard(product, "Out of Stock")
                    }
                    product.id == "PROD-3" -> {
                        // Producto especial: editable (admin mode)
                        EditableProductCard(
                            product = product,
                            onPriceChanged = { newPrice ->
                                // Aquí actualizarías el precio en el repositorio
                                selectedProductId = "Price updated to $$newPrice for ${product.id}"
                            }
                        )
                    }
                    else -> {
                        // Productos normales: clickeables
                        ClickableProductCard(
                            product = product,
                            onClick = {
                                selectedProductId = product.id
                            }
                        )
                    }
                }
                
                // ✅ Llamamos a Display() sin importar la implementación
                // Esto es LSP: todas las implementaciones son sustituibles
                productDisplay.Display()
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
                    text = "📚 FASE 1.3 - LSP",
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "Todas las tarjetas implementan ProductDisplay y son intercambiables. Clickeable (verde), Solo Lectura (gris), Editable (azul).",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductListScreenPreview() {
    SoftwarearchitectureTheme {
        ProductListScreen()
    }
}
