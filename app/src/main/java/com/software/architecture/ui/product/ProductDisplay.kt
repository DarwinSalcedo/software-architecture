package com.software.architecture.ui.product

import androidx.compose.runtime.Composable

/**
 * FASE 1.3 - Liskov Substitution Principle (LSP)
 * 
 * Interfaz base para mostrar productos
 * 
 * ✅ Esta interfaz NO asume ningún comportamiento específico
 * ✅ Todas las implementaciones pueden sustituirse entre sí
 * ✅ No hay precondiciones fuertes ni postcondiciones débiles
 * 
 * Principio clave de LSP:
 * "Si S es un subtipo de T, entonces los objetos de tipo T pueden ser
 * reemplazados por objetos de tipo S sin alterar las propiedades deseables
 * del programa"
 */
interface ProductDisplay {
    
    /**
     * Renderiza la visualización del producto
     * 
     * Contrato:
     * - DEBE mostrar información del producto
     * - NO debe lanzar excepciones
     * - Puede tener diferentes interacciones (click, edición, etc.)
     */
    @Composable
    fun Display()
}
