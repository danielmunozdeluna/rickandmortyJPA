# Rick and Morty — Persistencia con JPA

Proyecto en **Java** y **Jakarta Persistence (JPA)** sobre una base de datos relacional (`rickandmorty_db`) que modela personajes de *Rick and Morty* junto con su origen y ubicación, demostrando relaciones bidireccionales uno a uno y operaciones CRUD básicas.

## Cómo funciona

1. **Base de datos y datos iniciales:**
   - Crea la base de datos `rickandmorty_db` y las tablas `personajes`, `origin` y `location` (con claves foráneas `personaje_id` hacia `personajes(id)`).
   - Inserta 20 personajes iniciales y sus respectivos registros de origen y ubicación.
2. **Modelo de entidades JPA (`modelo`):**
   - `Personaje` mapea la tabla `personajes` y mantiene relaciones `@OneToOne(mappedBy = "personaje", cascade = CascadeType.ALL, orphanRemoval = true)` con `Origin` y `Location`.
   - `Origin` (`origin`) y `Location` (`location`) son propietarias de la relación mediante `@OneToOne` y `@JoinColumn(name = "personaje_id")`, con clave primaria autoincremental.
3. **Ejecución y flujo CRUD (`Main`):**
   - Inicializa `EntityManagerFactory` con la unidad de persistencia `"rickandmortyPU"` y crea un `EntityManager`.
   - **Crear (`persist`):** crea un nuevo `Personaje` (`Aqua Morty`, id `21`) junto con su `Origin` y `Location`, lo persiste en transacción y consulta todos los personajes con JPQL (`select p from Personaje p`).
   - **Actualizar (`merge`):** modifica el nombre del personaje (`"MODIFICADO Aqua Morty"`), guarda los cambios en transacción y vuelve a listar los registros.
   - **Eliminar (`remove`):** elimina el personaje creado dentro de una transacción y muestra el listado final.

## Estructura del proyecto

```text
src/
├── Main.java                 # Punto de entrada: unidad de persistencia y flujo CRUD de prueba
└── modelo/
    ├── Personaje.java        # Entidad principal (tabla personajes) y relaciones 1:1
    ├── Origin.java           # Entidad de origen (tabla origin)
    └── Location.java         # Entidad de ubicación (tabla location)