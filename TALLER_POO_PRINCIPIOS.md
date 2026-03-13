# Taller: Principios de Programación Orientada a Objetos

  
**Objetivo:** Poner en práctica los 4 pilares de la POO: Encapsulamiento, Abstracción, Herencia y Polimorfismo.

---

## Contexto del problema: Sistema de Gestión de Biblioteca

Se requiere desarrollar un **sistema de biblioteca por consola** que permita:

- Registrar diferentes tipos de materiales (Libros, Revistas, Películas)
- Prestar materiales a usuarios
- Calcular multas por retraso (cada tipo de material tiene reglas distintas)
- Mostrar información de cada material

---

## Requisitos por principio

### 1. **Encapsulamiento**

- Todos los atributos deben ser `private`
- Acceso solo mediante getters y setters cuando sea necesario
- Validar datos en los setters (ej: no permitir precios negativos)

### 2. **Abstracción**

- Crear una clase abstracta `MaterialBibliografico` como base
- Definir al menos un método abstracto que cada subclase deba implementar
- Sugerencia: `calcularMulta(int diasRetraso)` — cada material calcula la multa de forma diferente

### 3. **Herencia**

- `Libro`, `Revista` y `Pelicula` deben heredar de `MaterialBibliografico`
- Cada subclase agrega atributos propios:
  - **Libro:** número de páginas, autor
  - **Revista:** periodicidad (mensual, semanal), número de edición
  - **Pelicula:** duración en minutos, director

### 4. **Polimorfismo**

- Sobrescribir métodos como `mostrarInformacion()` y `calcularMulta()`
- Usar referencias del tipo base (`MaterialBibliografico`) para almacenar objetos de cualquier subclase
- El menú debe tratar todos los materiales de forma uniforme mediante polimorfismo

---

## Reglas de negocio para multas


| Tipo     | Días de préstamo | Multa por día de retraso |
| -------- | ---------------- | ------------------------ |
| Libro    | 14 días          | $5000 pesos              |
| Revista  | 7 días           | $3000 pesos              |
| Película | 3 días           | $10000 pesos             |


---

## Plantilla del menú (Main)

El programa debe tener un menú numérico como este:

```
=== BIBLIOTECA - MENÚ PRINCIPAL ===
1. Agregar material
2. Listar materiales
3. Simular préstamo (mostrar multa por retraso)
4. Salir

Seleccione una opción (1-4):
```

**Cómo leer la opción en Java:**

```java
Scanner scanner = new Scanner(System.in);
int opcion = scanner.nextInt();  // Lee un número
scanner.nextLine();              // Limpia el buffer (enter pendiente)
```

**Cómo imprimir en consola:**

```java
System.out.println("Texto a mostrar");
System.out.print("Sin salto de línea");
System.out.printf("Formato: %s - %d%n", texto, numero);
```

---

## Entregables esperados

1. Clase abstracta `MaterialBibliografico`
2. Clases `Libro`, `Revista`, `Pelicula`
3. Clase `Main` con menú funcional
4. Código que demuestre polimorfismo

---

## Pistas

- Usar `ArrayList<MaterialBibliografico>` para almacenar todos los materiales
- En el menú, puedes usar `for (MaterialBibliografico m : lista)` para recorrer y llamar `m.mostrarInformacion()` — ¡polimorfismo!
- El método `calcularMulta()` se comporta distinto según el tipo real del objeto

