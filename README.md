# Crónicas de Ébano

**EE. Diseño y Programación Orientada a Objetos**  
Universidad Veracruzana, campus Coatzacoalcos — Licenciatura en Ingeniería de Software  
Proyecto en **Java 17+**, **Maven** y **JUnit 5**.

---

## Sección I. Análisis de la problemática

### a) Clasificación de términos

| Término | Clase / Atributo / Método | Justificación (si es ambiguo) |
| :--- | :--- | :--- |
| **Jugador** | Clase | |
| **Nombre** | Atributo | |
| **Daño** | Atributo / Método *(Ambiguo)* | Es atributo (`danoBase` en `Arma`/`Enemigo`, `danoCausado` en `RegistroCombate`) y también parte del comportamiento (`recibirDano(int)` / `calcularAtaque()`). |
| **Equipo** | Clase | |
| **Poción** | Clase | |
| **Mazmorra** | Clase | |
| **Fuerza** | Atributo | |
| **Historial** | Atributo / Clase *(Ambiguo)* | Es un atributo colección (`List<RegistroCombate>`) en `Mazmorra`, pero cada entrada se modela como la clase inmutable `RegistroCombate`. |
| **Enemigo** | Clase | |
| **Capacidad** | Atributo | |

---

### b) Jerarquía entre `Personaje` y `Enemigo`

**Decisión:** Se propone una **superclase abstracta común llamada `Combatiente`**, de la cual heredan `Personaje` y `Enemigo`.

**Justificación (criterio de herencia):**
- Ambos cumplen la relación **"es-un"**: todo `Personaje` es un `Combatiente` y todo `Enemigo` es un `Combatiente`.
- Comparten estado común (`nombre`, `vidaActual`, `vidaMaxima`, `nivel`) y comportamiento común (`recibirDano(int)`, `estaVivo()`, `atacar(Combatiente)` y el cálculo polimórfico `calcularAtaque()`).
- Permite que un personaje ataque a un enemigo y viceversa mediante el tipo base `Combatiente` **sin usar `instanceof` ni conversiones de tipo (*casting*)**, evitando duplicación de código.
- Separar `Personaje` y `Enemigo` como subclases garantiza que únicamente `Personaje` posea `Inventario` y pertenezca a `Equipo`.

**Elementos abstractos:**
- **Clases abstractas:** `Combatiente`, `Personaje`, `Enemigo` y `Objeto`.
- **Métodos abstractos:**
  - `calcularAtaque(): int` en `Combatiente` (implementado en `Guerrero`, `Mago`, `Arquero`, `Orco` y `Dragon`).
  - `usar(Personaje): void` en `Objeto` (implementado en `Arma` y `Pocion`).

---

### c) Ambigüedades identificadas en el enunciado

1. **Destino de los objetos al morir un personaje ("caen al suelo del mapa"):**
   - **Ambigüedad:** El enunciado indica que los objetos del inventario caen al suelo del mapa al morir el personaje, pero no especifica si el suelo es una clase aparte ni si los objetos pueden volver a recogerse.
   - **Interpretación:** El suelo del mapa se modela como una colección consultable (`objetosEnSuelo`) dentro de `Mazmorra` donde se depositan los objetos liberados al morir un personaje.
   - **Impacto en el diseño:** Confirma la relación de **agregación** entre `Inventario` y `Objeto` (frente a la **composición** entre `Personaje` e `Inventario`) e incorpora `soltarObjetos(): List<Objeto>` en `Personaje`.

2. **Efecto de `Arma` sobre el ataque del personaje:**
   - **Ambigüedad:** Se indica que `Arma` tiene `daño base`, pero no se detalla si se suma al ataque o si reemplaza la fórmula del personaje.
   - **Interpretación:** Cada subtipo conserva su fórmula base en `calcularAtaque()`, y al usar un `Arma` (`usar(Personaje)`) se equipa para aportar su `danoBase` mediante el método sobrecargado `atacar(Combatiente, int bonus)`.
   - **Impacto en el diseño:** Mantiene limpias y verificables las fórmulas de `calcularAtaque()` en las pruebas unitarias y da un uso real a la sobrecarga de `atacar`.

---

## Sección II. Diseño: diagrama de clases UML

![Diagrama de Clases UML - Crónicas de Ébano](docs/uml_cronicas_ebano.png)

> Archivo editable en draw.io: [docs/uml_cronicas_ebano.drawio](docs/uml_cronicas_ebano.drawio)

### Paquetes
- **`entidades`**: `Combatiente`, `Jugador`, `Personaje`, `Guerrero`, `Mago`, `Arquero`, `Enemigo`, `Orco`, `Dragon`.
- **`inventario`**: `Inventario`, `Objeto`, `Arma`, `Pocion`.
- **`combate`**: `Equipo`, `Mazmorra`, `RegistroCombate`.

### Relaciones y multiplicidades
- **Herencia (`──▷`):** `Combatiente` ← `Personaje`, `Enemigo`; `Personaje` ← `Guerrero`, `Mago`, `Arquero`; `Enemigo` ← `Orco`, `Dragon`; `Objeto` ← `Arma`, `Pocion`.
- **Composición (`◆──`):**
  - `Personaje` (`1`) **◆──** (`1`) `Inventario`
  - `Mazmorra` (`1`) **◆──** (`0..*`) `RegistroCombate`
- **Agregación (`◇──`):**
  - `Inventario` (`0..1`) **◇──** (`0..*`) `Objeto`
  - `Equipo` (`0..1`) **◇──** (`0..3`) `Personaje`
- **Asociación (`──→`):**
  - `Jugador` (`1`) **──→** (`1`) `Personaje` (`controla`)
  - `Mazmorra` (`1`) **──→** (`1`) `Equipo` (`enfrenta`)
  - `Mazmorra` (`1`) **──→** (`1..*`) `Enemigo` (`contiene`)

### Justificación: Agregación entre `Inventario` y `Objeto`
Se eligió **agregación** (`Inventario "0..1" ◇── "0..*" Objeto`) y **no composición** porque los objetos tienen un **ciclo de vida independiente** al del inventario. Cuando un personaje es eliminado definitivamente, su inventario deja de existir (**composición** `Personaje ◆── Inventario`), pero los objetos que contenía **no se destruyen**, sino que caen al suelo del mapa y siguen existiendo.

---

## Sección III. Implementación en Java

### Fórmulas de ataque implementadas (R1)

| Clase | Fórmula de `calcularAtaque()` | Regla adicional |
| :--- | :--- | :--- |
| **`Guerrero`** | `fuerza + 2 * nivel` | — |
| **`Mago`** | `2 * poderMagico + nivel` | Gasta `10` de maná por hechizo; si `mana < 10`, retorna `0`. |
| **`Arquero`** | `punteria + nivel` | Gasta `1` flecha por disparo; si `flechas == 0`, retorna `0`. |
| **`Orco`** | `danoBase + furia + nivel` | — |
| **`Dragon`** | `danoBase + 2 * poderFuego + 2 * nivel` | Siempre causa mayor daño que un `Orco` equivalente. |

### Métodos sobrecargados (R6)
- En **`entidades.Combatiente`**:
  - `atacar(Combatiente objetivo)` — ataca usando el daño base calculado polimórficamente.
  - `atacar(Combatiente objetivo, int bonus)` — suma un bono adicional (por ejemplo, `danoBase` del arma equipada) siempre que el ataque base sea mayor que `0`.
- En **`inventario.Inventario`**:
  - `agregar(Objeto obj)` — agrega un único objeto validando `capacidadMaxima`.
  - `agregar(List<Objeto> objs)` — agrega una lista completa validando previamente que el peso combinado no exceda `capacidadMaxima`.

### Requerimientos cubiertos (R1–R8)
- **R1:** Herencia y polimorfismo mediante `Combatiente` sin `instanceof` ni *casting*; la vida nunca baja de `0` ni supera `vidaMaxima`.
- **R2:** `Objeto` abstracto con `Arma` y `Pocion` (restaura vida sin exceder el máximo y se elimina del inventario); `Inventario` lanza `IllegalStateException` con mensaje claro si se excede la capacidad.
- **R3:** Al llegar la vida de un `Personaje` a `0`, `soltarObjetos()` elimina la referencia al inventario (`null`, composición) y deposita los objetos en `objetosEnSuelo` (agregación).
- **R4:** `Equipo` admite hasta 3 personajes (el 4.º lanza `IllegalStateException`), permite cambiar de equipo automáticamente y `disolver()` conserva vivos y sin equipo a sus integrantes.
- **R5:** `Mazmorra` ejecuta combates por rondas, registra cada ataque en `RegistroCombate` inmutable (`final`), devuelve el historial como lista de solo lectura (`Collections.unmodifiableList`) y disuelve el equipo al terminar.
- **R7:** `Main` ejecuta en orden el escenario completo en consola (creación, excepciones de inventario y equipo, uso de poción en combate, muerte de un personaje con caída de objetos, disolución del equipo, reagrupación de sobrevivientes e historial completo).
- **R8:** Suite de **8 pruebas unitarias en JUnit 5**.

---

## Compilación, ejecución y pruebas

### Requisitos
- **Java 17** o superior
- **Apache Maven 3.8+**

### Comandos

```bash
# Compilar y ejecutar las pruebas unitarias (JUnit 5)
mvn test

# Compilar y ejecutar la clase principal de demostración (Main)
mvn compile
java -cp target/classes Main
```

### Resumen de pruebas unitarias (JUnit 5)

| Clase de prueba | Pruebas incluidas | Qué verifica |
| :--- | :---: | :--- |
| `entidades.PersonajeTest` | 3 | Fórmulas de ataque (`Guerrero`, `Mago` con/sin maná, `Arquero` con/sin flechas, `Dragon > Orco`), límites de vida en `recibirDano`/`Pocion` y sobrecarga `atacar`. |
| `inventario.InventarioTest` | 2 | Rechazo con excepción al exceder capacidad (incluyendo `agregar(List<Objeto>)`) y eliminación de inventario + caída de objetos al suelo al morir el personaje. |
| `combate.EquipoTest` | 2 | Rechazo del cuarto miembro, cambio de equipo y disolución conservando personajes vivos y sin equipo. |
| `combate.MazmorraTest` | 1 | Registro exacto de atacante/objetivo/daño en `RegistroCombate`, historial inmodificable y disolución automática del equipo al terminar. |

---

## Estructura del proyecto

```text
cronicas-de-ebano/
├── pom.xml
├── README.md
├── docs/
│   ├── uml_cronicas_ebano.png
│   └── uml_cronicas_ebano.drawio
└── src/
    ├── main/java/
    │   ├── Main.java
    │   ├── entidades/
    │   │   ├── Combatiente.java
    │   │   ├── Jugador.java
    │   │   ├── Personaje.java
    │   │   ├── Guerrero.java
    │   │   ├── Mago.java
    │   │   ├── Arquero.java
    │   │   ├── Enemigo.java
    │   │   ├── Orco.java
    │   │   └── Dragon.java
    │   ├── inventario/
    │   │   ├── Inventario.java
    │   │   ├── Objeto.java
    │   │   ├── Arma.java
    │   │   └── Pocion.java
    │   └── combate/
    │       ├── Equipo.java
    │       ├── Mazmorra.java
    │       └── RegistroCombate.java
    └── test/java/
        ├── entidades/PersonajeTest.java
        ├── inventario/InventarioTest.java
        └── combate/
            ├── EquipoTest.java
            └── MazmorraTest.java
```
