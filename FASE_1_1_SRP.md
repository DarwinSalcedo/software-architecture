# FASE 1.1 - Single Responsibility Principle (SRP)

## 📌 Información del Commit

**Rama:** `feature/solid-srp-separate-ui-logic`  
**Mensaje del Commit:** `refactor: extract product validation and formatting logic from ProductScreen to comply with SRP`

---

## 🎯 Contexto Teórico

El código inicial violaba SRP porque `ProductScreen` tendría **3 responsabilidades**:
1. **Renderizar UI** (Composables)
2. **Validar datos** de producto
3. **Formatear precios**

Esto dificulta el **testing**, **reutilización** y **mantenimiento**. La solución es extraer la lógica de negocio a clases dedicadas, dejando que el Composable solo coordine la UI.

---

## 💻 Estructura del Código

### ✅ Clases Creadas (Cumpliendo SRP)

```
app/src/main/java/com/software/architecture/
├── domain/
│   ├── validation/
│   │   └── ProductValidator.kt      # Responsabilidad: Validar datos
│   └── formatting/
│       └── PriceFormatter.kt         # Responsabilidad: Formatear precios
└── ui/
    └── product/
        └── ProductScreen.kt          # Responsabilidad: Coordinar UI
```

### 📋 Responsabilidades Separadas

| Clase | Responsabilidad | Razón para Cambiar |
|-------|----------------|-------------------|
| `ProductValidator` | Validar nombre y precio de productos | Cambios en reglas de validación |
| `PriceFormatter` | Formatear precios con símbolos y locales | Cambios en formato de presentación |
| `ProductScreen` | Coordinar UI y mostrar datos | Cambios en diseño visual |

---

## 🔬 Explicación Técnica

### ✅ Ventajas de esta Refactorización

| Aspecto | ❌ Violando SRP | ✅ Cumpliendo SRP |
|---------|----------------|-------------------|
| **Testabilidad** | Imposible testear validación sin Compose/Android | `ProductValidator` y `PriceFormatter` son **POJO testeables** |
| **Reutilización** | Lógica atada al Composable | Clases reutilizables en ViewModels, UseCases, Workers |
| **Mantenimiento** | Cambiar formato requiere modificar UI | Cambios aislados en `PriceFormatter` |
| **Memoria** | Composable carga toda la lógica | Clases ligeras, instanciables solo cuando se necesitan |
| **Desacoplamiento** | UI depende de detalles de implementación | UI depende de **abstracciones** |

### 🧪 Tests Unitarios

Se crearon **tests exhaustivos** para ambas clases:

- **`ProductValidatorTest.kt`**: 15 tests cubriendo todos los casos de validación
- **`PriceFormatterTest.kt`**: 11 tests cubriendo formateo y localización

**Ventaja clave**: Estos tests se ejecutan **sin emulador**, son **rápidos** y **no dependen de Android Framework**.

---

## 🚀 Cómo Ejecutar

### 1. Ejecutar la App

```bash
./gradlew installDebug
```

### 2. Ejecutar Tests Unitarios

```bash
./gradlew test
```

### 3. Ver Resultados de Tests

```bash
./gradlew test --info
```

---

## 🎓 Lecciones Clave

### 1️⃣ Una Clase = Una Razón para Cambiar
- `ProductValidator` solo cambia si cambian las **reglas de validación**
- `PriceFormatter` solo cambia si cambia el **formato de precios**
- `ProductScreen` solo cambia si cambia el **diseño de UI**

### 2️⃣ Separar "Qué" del "Cómo"
- **ProductScreen** dice **qué** hacer (coordina el flujo)
- **Clases especializadas** dicen **cómo** hacerlo (implementan la lógica)

### 3️⃣ Preparación para Dependency Injection
Ahora puedes inyectar estas dependencias fácilmente con **Hilt**:

```kotlin
@Composable
fun ProductScreen(
    validator: ProductValidator = hiltViewModel(),
    priceFormatter: PriceFormatter = hiltViewModel()
) { ... }
```

### 4️⃣ Testabilidad Sin Mocks Complejos
```kotlin
// ✅ Test simple y directo
@Test
fun `validatePrice returns error for negative price`() {
    val result = validator.validatePrice("-10.0")
    assertTrue(result is ValidationResult.Error)
}
```

---

## 📱 Captura de Pantalla

La app muestra:
- Campo de texto para **nombre del producto**
- Campo de texto para **precio**
- Botón **"Add to Cart"**
- Mensaje de confirmación con precio formateado
- Card educativo explicando SRP

---

## 🔄 Próximos Pasos

**FASE 1.2 - OCP (Open/Closed Principle)**  
Implementaremos un sistema de descuentos extensible sin modificar código existente.

---

## 📚 Referencias

- [SOLID Principles - Uncle Bob](https://blog.cleancoder.com/uncle-bob/2020/10/18/Solid-Relevance.html)
- [Single Responsibility Principle](https://en.wikipedia.org/wiki/Single-responsibility_principle)
- [Clean Architecture - Robert C. Martin](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
