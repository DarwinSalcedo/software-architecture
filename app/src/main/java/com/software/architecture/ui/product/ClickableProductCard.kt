package com.software.architecture.ui.product

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.model.Product

/**
 * FASE 1.3 - Liskov Substitution Principle (LSP)
 * 
 * Tarjeta de producto CLICKEABLE
 * 
 * ✅ Implementa ProductDisplay correctamente
 * ✅ AGREGA funcionalidad (onClick) sin violar el contrato base
 * ✅ Puede sustituir a ProductDisplay sin problemas
 */
class ClickableProductCard(
    private val product: Product,
    private val onClick: () -> Unit
) : ProductDisplay {
    
    @Composable
    override fun Display() {
        Card(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            ProductContent(product)
        }
    }
}

/**
 * Contenido compartido de la tarjeta de producto
 */
@Composable
private fun ProductContent(product: Product) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = product.name,
            style = MaterialTheme.typography.titleMedium
        )
        
        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "$${String.format("%.2f", product.price)}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            
            Text(
                text = if (product.isAvailable) "In Stock: ${product.stock}" else "Out of Stock",
                style = MaterialTheme.typography.bodySmall,
                color = if (product.isAvailable) 
                    MaterialTheme.colorScheme.tertiary 
                else 
                    MaterialTheme.colorScheme.error
            )
        }
    }
}
