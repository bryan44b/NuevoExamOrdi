# Crónicas de Ébano

Proyecto de Diseño y Programación Orientada a Objetos (Java 17 + Maven + JUnit 5).

---

## Sección I. Análisis de la problemática

### a) Clasificación de términos

| Término | Clase / Atributo / Método | Justificación (si es ambiguo) |
| :--- | :--- | :--- |
| **Jugador** | Clase | |
| **Nombre** | Atributo | |
| **Daño** | Atributo / Método *(Ambiguo)* | Es atributo (`danoBase` en `Arma`/`Enemigo`, `danoCausado` en `RegistroCombate`) y también parte del comportamiento al atacar/recibir daño (`recibirDano(int)`). |
| **Equipo** | Clase | |
| **Poción** | Clase | |
| **Mazmorra** | Clase | |
| **Fuerza** | Atributo | |
| **Historial** | Atributo / Clase *(Ambiguo)* | Es un atributo colección (`List<RegistroCombate>`) dentro de `Mazmorra`, pero cada entrada se modela como la clase inmutable `RegistroCombate`. |
| **Enemigo** | Clase | |
| **Capacidad** | Atributo | |

---

### b) Jerarquía entre `Personaje` y `Enemigo`

**Decisión:** Sí, se propone una **superclase abstracta común llamada `Combatiente`**, de la cual heredan `Personaje` y `Enemigo`.

**Justificación (criterio de herencia):**
- Ambos cumplen estrictamente con la relación **"es-un"** (`Personaje` es un `Combatiente` y `Enemigo` es un `Combatiente`).
- Comparten tanto **estado** (`nombre`, `vidaActual`, `vidaMaxima`, `nivel`) como **comportamiento** (`recibirDano(int)`, `estaVivo()`, `atacar(Combatiente)` y el cálculo polimórfico del ataque `calcularAtaque()`).
- Usar una superclase abstracta evita duplicación de código y permite que un `Personaje` ataque a un `Enemigo` y viceversa mediante el tipo base `Combatiente`, **sin usar `instanceof` ni conversiones de tipo (*casting*)**.
- Mantener `Personaje` y `Enemigo` como subclases separadas garantiza que únicamente `Personaje` posea `Inventario` y pueda integrarse a un `Equipo`, respetando las restricciones del dominio.

**Elementos abstractos:**
- **Clases abstractas:** `Combatiente`, `Personaje`, `Enemigo` (y `Objeto` en el paquete `inventario`).
- **Métodos abstractos:**
  - `calcularAtaque(): int` en `Combatiente` (implementado en `Guerrero`, `Mago`, `Arquero`, `Orco` y `Dragon`).
  - `usar(Personaje): void` en `Objeto` (implementado en `Arma` y `Pocion`).

---

### c) Ambigüedad identificada en el enunciado

1. **Ambigüedad principal — Destino de los objetos al morir un personaje ("caen al suelo del mapa"):**
   - **Problema:** El enunciado indica que al eliminarse definitivamente un personaje, su inventario desaparece pero los objetos *"caen al suelo del mapa"*, sin especificar si existe una clase `Mapa`/`Suelo`, si el suelo tiene límite de peso o si otros personajes pueden recogerlos.
   - **Interpretación:** Se interpreta el suelo del mapa como una colección independiente de objetos (`List<Objeto>`) gestionada a nivel de simulación/mazmorra, donde se depositan los objetos liberados por el personaje al morir para poder consultarlos posteriormente.
   - **Impacto en el diseño:** Determina que la relación entre `Inventario` y `Objeto` sea **agregación** (los objetos sobreviven al inventario), mientras que `Personaje` → `Inventario` es **composición**, e introduce el método `soltarObjetos(): List<Objeto>` en `Personaje`.

2. **Ambigüedad secundaria — Relación entre `Arma` y el cálculo de ataque:**
   - **Problema:** Se indica que `Arma` tiene un `daño base`, pero no se especifica si debe equiparse obligatoriamente para atacar ni cómo se combina con las fórmulas de ataque de cada subtipo de personaje.
   - **Interpretación:** Cada subtipo de `Personaje` calcula su ataque base según su fórmula (`Guerrero`, `Mago`, `Arquero`) y `Arma` implementa `usar(Personaje)` para equiparse o aportar una bonificación opcional (compatible con la sobrecarga `atacar(Combatiente, int bonus)`).
   - **Impacto en el diseño:** Permite mantener desacoplado el cálculo polimórfico `calcularAtaque()` de la existencia de un arma equipada, evitando dependencias nulas o condicionales innecesarios.

---

## Sección II. Diseño: diagrama de clases UML

![Diagrama de Clases UML - Crónicas de Ébano](docs/uml_cronicas_ebano.png)

> Archivo editable en draw.io: [docs/uml_cronicas_ebano.drawio](docs/uml_cronicas_ebano.drawio)

### Paquetes del proyecto
- **`entidades`**: `Combatiente`, `Jugador`, `Personaje`, `Guerrero`, `Mago`, `Arquero`, `Enemigo`, `Orco`, `Dragon`.
- **`inventario`**: `Inventario`, `Objeto`, `Arma`, `Pocion`.
- **`combate`**: `Equipo`, `Mazmorra`, `RegistroCombate`.

### Relaciones y multiplicidades
- **Herencia (`──▷`):**
  - `Combatiente` ← `Personaje`, `Enemigo`
  - `Personaje` ← `Guerrero`, `Mago`, `Arquero`
  - `Enemigo` ← `Orco`, `Dragon`
  - `Objeto` ← `Arma`, `Pocion`
- **Composición (`◆──`):**
  - `Personaje` (`1`) **◆──** (`1`) `Inventario` *(el personaje crea su propio inventario; si muere definitivamente, el inventario deja de existir)*.
  - `Mazmorra` (`1`) **◆──** (`0..*`) `RegistroCombate` *(el historial de combates pertenece exclusivamente a la mazmorra)*.
- **Agregación (`◇──`):**
  - `Inventario` (`0..1`) **◇──** (`0..*`) `Objeto` *(los objetos sobreviven aunque el inventario desaparezca)*.
  - `Equipo` (`0..1`) **◇──** (`0..3`) `Personaje` *(al disolver el equipo, los personajes siguen existiendo)*.
- **Asociación (`──→`):**
  - `Jugador` (`1`) **──→** (`1`) `Personaje` (`controla`)
  - `Mazmorra` (`1`) **──→** (`1`) `Equipo` (`enfrenta`)
  - `Mazmorra` (`1`) **──→** (`1..*`) `Enemigo` (`contiene`)

### Sobrecarga de métodos
- En `Combatiente`: `atacar(Combatiente objetivo)` y `atacar(Combatiente objetivo, int bonus)`.
- En `Inventario`: `agregar(Objeto obj)` y `agregar(List<Objeto> objs)`.

### Justificación: Agregación entre `Inventario` y `Objeto`
Se eligió **agregación** (`Inventario "0..1" ◇── "0..*" Objeto`) y **no composición** porque los objetos tienen un **ciclo de vida independiente** al del inventario. Cuando un personaje es eliminado definitivamente, su inventario deja de existir (**composición** con `Personaje`), pero los objetos que contenía **no se destruyen**, sino que caen al suelo del mapa y siguen existiendo.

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
