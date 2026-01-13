package com.software.architecture.domain.factory

import com.software.architecture.domain.model.Product

/**
 * FASE 2.3 - Factory Pattern
 * 
 * Factory para crear Productos Digitales
 * 
 * ✅ Encapsula la lógica de creación de productos digitales
 * ✅ Genera automáticamente URL, tamaño de archivo, formato
 */
class DigitalProductFactory : ProductFactory {
    
    private var productCounter = 0
    
    override fun createProduct(
        name: String,
        price: Double,
        description: String
    ): Product.DigitalProduct {
        productCounter++
        
        return Product.DigitalProduct(
            id = "DIGI-${System.currentTimeMillis()}-$productCounter",
            name = name,
            price = price,
            description = description,
            downloadUrl = generateDownloadUrl(name),
            fileSize = calculateFileSize(price),
            format = detectFormat(name)
        )
    }
    
    override fun getProductType(): String = "Digital Product"
    
    /**
     * Genera URL de descarga
     */
    private fun generateDownloadUrl(name: String): String {
        val slug = name.lowercase().replace(" ", "-")
        return "https://downloads.example.com/$slug"
    }
    
    /**
     * Estima tamaño de archivo basado en precio
     */
    private fun calculateFileSize(price: Double): String {
        return when {
            price < 20 -> "50 MB"
            price < 50 -> "500 MB"
            price < 100 -> "2 GB"
            else -> "10 GB"
        }
    }
    
    /**
     * Detecta formato basado en nombre
     */
    private fun detectFormat(name: String): String {
        return when {
            name.contains("ebook", ignoreCase = true) -> "PDF"
            name.contains("course", ignoreCase = true) -> "MP4"
            name.contains("software", ignoreCase = true) -> "EXE"
            name.contains("music", ignoreCase = true) -> "MP3"
            else -> "ZIP"
        }
    }
}
