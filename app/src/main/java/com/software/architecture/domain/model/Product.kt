package com.software.architecture.domain.model

/**
 * FASE 1.3 - Liskov Substitution Principle (LSP)
 * 
 * Modelo de datos de un producto en el E-commerce
 */
data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val description: String,
    val imageUrl: String = "",
    val stock: Int = 0,
    val isAvailable: Boolean = true
) {
    companion object {
        fun createSample(id: Int): Product {
            return Product(
                id = "PROD-$id",
                name = "Product $id",
                price = (50..500).random().toDouble(),
                description = "Description for product $id",
                stock = (0..100).random(),
                isAvailable = (0..100).random() > 20
            )
        }
    }
}
