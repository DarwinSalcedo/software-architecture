package com.software.architecture.domain.model

/**
 * FASE 1.5 - Dependency Inversion Principle (DIP)
 * 
 * Modelo de un producto en el catálogo
 */
data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val category: String,
    val stock: Int
) {
    companion object {
        fun createSamples(): List<Product> {
            return listOf(
                Product("P001", "Laptop", 999.99, "Electronics", 10),
                Product("P002", "Mouse", 29.99, "Electronics", 50),
                Product("P003", "Keyboard", 79.99, "Electronics", 30),
                Product("P004", "Monitor", 299.99, "Electronics", 15),
                Product("P005", "Headphones", 149.99, "Electronics", 25)
            )
        }
    }
}
