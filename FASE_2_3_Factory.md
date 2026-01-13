# FASE 2.3 - Factory Pattern

## 📌 Información del Commit

**Rama:** `feature/patterns-factory-product-creation`  
**Mensaje del Commit:** `feat: implement Factory pattern for creating different product types`

---

## 🎯 Contexto Teórico

**Factory Pattern** es un patrón de diseño creacional que proporciona una interfaz para crear objetos, permitiendo que las subclases decidan qué clase instanciar.

### ❌ Problema:

Crear objetos complejos directamente resulta en:
- Cliente conoce detalles de construcción
- Lógica de creación duplicada
- Difícil mantener consistencia

---

## 💻 Código Implementado

### ❌ **ANTES** - Creación Manual

```kotlin
val product = when (type) {
    "PHYSICAL" -> Product.PhysicalProduct(
        id = generateId(),
        name = name,
        price = price,
        description = desc,
        weight = calculateWeight(),        // ❌ Cliente debe saber esto
        dimensions = calculateDimensions(), // ❌ Lógica duplicada
        requiresShipping = true
    )
    "DIGITAL" -> Product.DigitalProduct(
        id = generateId(),
        name = name,
        price = price,
        description = desc,
        downloadUrl = generateUrl(),
        fileSize = calculateSize(),
        format = detectFormat()
    )
    // ...
}
```

---

### ✅ **DESPUÉS** - Factory Pattern

#### **1. Product Hierarchy:**

```kotlin
sealed class Product {
    data class PhysicalProduct(...) : Product()
    data class DigitalProduct(...) : Product()
    data class ServiceProduct(...) : Product()
}
```

#### **2. Factory Interface:**

```kotlin
interface ProductFactory {
    fun createProduct(name: String, price: Double, description: String): Product
    fun getProductType(): String
    
    companion object {
        fun getFactory(type: String): ProductFactory {
            return when (type.uppercase()) {
                "PHYSICAL" -> PhysicalProductFactory()
                "DIGITAL" -> DigitalProductFactory()
                "SERVICE" -> ServiceProductFactory()
                else -> throw IllegalArgumentException()
            }
        }
    }
}
```

#### **3. Concrete Factories:**

```kotlin
class PhysicalProductFactory : ProductFactory {
    override fun createProduct(...): Product.PhysicalProduct {
        return Product.PhysicalProduct(
            id = generateId(),
            weight = calculateWeight(price),  // ✅ Factory sabe cómo calcular
            dimensions = calculateDimensions(price),
            // ...
        )
    }
}
```

---

## 🔬 Explicación Técnica

### ✅ **Ventajas del Factory Pattern**

| Aspecto | ❌ Sin Factory | ✅ Con Factory |
|---------|----------------|----------------|
| **Encapsulación** | Cliente conoce detalles | Factory encapsula creación |
| **Consistencia** | Lógica duplicada | Lógica centralizada |
| **OCP** | Modificar código existente | Agregar nueva factory |
| **Mantenibilidad** | Difícil | Fácil |

### 🎯 **Características:**

- ✅ **Encapsulación**: Lógica de creación oculta
- ✅ **Generación Automática**: Atributos calculados automáticamente
- ✅ **Factory Method**: [getFactory()](file:///Users/darwinsalcedo/Documents/dev/software-architecture/app/src/main/java/com/software/architecture/domain/factory/ProductFactory.kt#71-82) selecciona factory apropiada
- ✅ **Extensibilidad**: Agregar tipo = nueva factory

---

## 📱 Funcionalidad de la App

La app muestra un **formulario de creación de productos** con:

1. **Product Type Selection** - 3 opciones:
   - Physical Product (peso, dimensiones, shipping)
   - Digital Product (URL, tamaño, formato)
   - Service (duración, ubicación, appointment)

2. **Product Details** - Nombre, precio, descripción

3. **Create Button** - Usa Factory pattern

4. **Result Card** - Muestra producto creado con atributos específicos generados automáticamente

---

## 🏗️ Estructura del Proyecto

```
app/src/main/java/com/software/architecture/
├── domain/
│   ├── model/
│   │   └── Product.kt                      # Sealed class
│   └── factory/
│       ├── ProductFactory.kt               # ✅ Interface + Factory Method
│       ├── PhysicalProductFactory.kt       # ✅ Concrete Factory
│       ├── DigitalProductFactory.kt        # ✅ Concrete Factory
│       └── ServiceProductFactory.kt        # ✅ Concrete Factory
└── ui/
    └── factory/
        └── ProductFactoryScreen.kt
```

---

## 🎓 Lecciones Clave

### 1️⃣ **Cuándo Usar Factory**
- Creación de objetos compleja
- Múltiples variantes de un tipo
- Necesitas encapsular lógica de creación

### 2️⃣ **Tipos de Factory**
- **Simple Factory**: Un método que decide qué crear
- **Factory Method**: Subclases deciden qué crear
- **Abstract Factory**: Familias de objetos relacionados

### 3️⃣ **Relación con SOLID**
- ✅ **SRP**: Factory tiene una responsabilidad
- ✅ **OCP**: Agregar tipo sin modificar código
- ✅ **DIP**: Cliente depende de abstracción
