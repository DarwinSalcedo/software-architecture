package com.software.architecture.ui.product

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.software.architecture.domain.model.Product

/**
 * FASE 1.3 - Liskov Substitution Principle (LSP)
 * 
 * Tarjeta de producto EDITABLE
 * 
 * ✅ Implementa ProductDisplay correctamente
 * ✅ AGREGA funcionalidad de edición sin violar el contrato base
 * ✅ Puede sustituir a ProductDisplay sin problemas
 * 
 * Caso de uso: Panel de administración para editar precios
 */
class EditableProductCard(
    private val product: Product,
    private val onPriceChanged: (Double) -> Unit
) : ProductDisplay {
    
    @Composable
    override fun Display() {
        var isEditing by remember { mutableStateOf(false) }
        var editedPrice by remember { mutableStateOf(product.price.toString()) }
        
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Badge de editable
                Surface(
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = "Admin Mode - Editable",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
                
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium
                )
                
                Text(
                    text = product.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                // Precio editable
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (isEditing) {
                        OutlinedTextField(
                            value = editedPrice,
                            onValueChange = { editedPrice = it },
                            label = { Text("Price") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        
                        IconButton(
                            onClick = {
                                editedPrice.toDoubleOrNull()?.let { newPrice ->
                                    onPriceChanged(newPrice)
                                    isEditing = false
                                }
                            }
                        ) {
                            Text("✓", style = MaterialTheme.typography.titleLarge)
                        }
                    } else {
                        Text(
                            text = "$${String.format("%.2f", product.price)}",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        IconButton(onClick = { isEditing = true }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit price")
                        }
                    }
                }
                
                Text(
                    text = "Stock: ${product.stock}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiary
                )
            }
        }
    }
}
