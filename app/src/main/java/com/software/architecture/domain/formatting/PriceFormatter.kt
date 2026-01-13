package com.software.architecture.domain.formatting

import java.text.NumberFormat
import java.util.Locale

/**
 * FASE 1.1 - Single Responsibility Principle (SRP)
 * 
 * Esta clase tiene UNA SOLA RESPONSABILIDAD: Formatear precios.
 * 
 * ✅ Ventajas:
 * - Lógica de formateo centralizada y reutilizable
 * - Fácil de testear sin UI
 * - Cambios en formato no afectan otras capas
 */
class PriceFormatter {
    
    /**
     * Formatea un precio con símbolo de moneda
     * Agrega separador de miles para precios >= 1000
     * 
     * Ejemplo:
     * - 99.99 -> "$99.99"
     * - 1234.56 -> "$1,234.56"
     */
    fun format(price: Double, currencySymbol: String = "$"): String {
        return when {
            price >= 1000 -> String.format("%s%,.2f", currencySymbol, price)
            else -> String.format("%s%.2f", currencySymbol, price)
        }
    }
    
    /**
     * Formatea un precio usando configuración regional (Locale)
     * Útil para internacionalización
     * 
     * Ejemplo:
     * - Locale.US: $1,234.56
     * - Locale.GERMANY: 1.234,56 €
     */
    fun formatWithCurrency(price: Double, locale: Locale = Locale.US): String {
        val formatter = NumberFormat.getCurrencyInstance(locale)
        return formatter.format(price)
    }
}
