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

```
```sql
CREATE DATABASE IF NOT EXISTS rickandmorty_db;
USE rickandmorty_db;

CREATE TABLE personajes (
    id BIGINT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    status VARCHAR(50),
    species VARCHAR(100),
    type VARCHAR(255),
    gender VARCHAR(50)
);

CREATE TABLE origin (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    personaje_id BIGINT NOT NULL,
    name VARCHAR(255),
    url VARCHAR(255),
    CONSTRAINT fk_origin_personaje FOREIGN KEY (personaje_id) REFERENCES personajes(id)
);

CREATE TABLE location (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    personaje_id BIGINT NOT NULL,
    name VARCHAR(255),
    url VARCHAR(255),
    CONSTRAINT fk_location_personaje FOREIGN KEY (personaje_id) REFERENCES personajes(id)
);

INSERT INTO personajes (id, name, status, species, type, gender) VALUES
(1, 'Rick Sanchez', 'Alive', 'Human', '', 'Male'),
(2, 'Morty Smith', 'Alive', 'Human', '', 'Male'),
(3, 'Summer Smith', 'Alive', 'Human', '', 'Female'),
(4, 'Beth Smith', 'Alive', 'Human', '', 'Female'),
(5, 'Jerry Smith', 'Alive', 'Human', '', 'Male'),
(6, 'Abadango Cluster Princess', 'Alive', 'Alien', '', 'Female'),
(7, 'Abradolf Lincler', 'unknown', 'Human', 'Genetic experiment', 'Male'),
(8, 'Adjudicator Rick', 'Dead', 'Human', '', 'Male'),
(9, 'Agency Director', 'Dead', 'Human', '', 'Male'),
(10, 'Alan Rails', 'Dead', 'Human', 'Superhuman (Ghost trains summoner)', 'Male'),
(11, 'Albert Einstein', 'Dead', 'Human', '', 'Male'),
(12, 'Alexander', 'Dead', 'Human', '', 'Male'),
(13, 'Alien Googah', 'unknown', 'Alien', '', 'unknown'),
(14, 'Alien Morty', 'unknown', 'Alien', '', 'Male'),
(15, 'Alien Rick', 'unknown', 'Alien', '', 'Male'),
(16, 'Amish Cyborg', 'Dead', 'Alien', 'Parasite', 'Male'),
(17, 'Annie', 'Alive', 'Human', '', 'Female'),
(18, 'Antenna Morty', 'Alive', 'Human', 'Human with antennae', 'Male'),
(19, 'Antenna Rick', 'unknown', 'Human', 'Human with antennae', 'Male'),
(20, 'Ants in my Eyes Johnson', 'unknown', 'Human', 'Human with ants in his eyes', 'Male');

INSERT INTO origin (personaje_id, name, url) VALUES
(1, 'Earth (C-137)', 'https://rickandmortyapi.com/api/location/1'),
(2, 'unknown', ''),
(3, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(4, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(5, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(6, 'Abadango', 'https://rickandmortyapi.com/api/location/2'),
(7, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(8, 'unknown', ''),
(9, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(10, 'unknown', ''),
(11, 'Earth (C-137)', 'https://rickandmortyapi.com/api/location/1'),
(12, 'Earth (C-137)', 'https://rickandmortyapi.com/api/location/1'),
(13, 'unknown', ''),
(14, 'unknown', ''),
(15, 'unknown', ''),
(16, 'unknown', ''),
(17, 'Earth (C-137)', 'https://rickandmortyapi.com/api/location/1'),
(18, 'unknown', ''),
(19, 'unknown', ''),
(20, 'unknown', '');

INSERT INTO location (personaje_id, name, url) VALUES
(1, 'Citadel of Ricks', 'https://rickandmortyapi.com/api/location/3'),
(2, 'Citadel of Ricks', 'https://rickandmortyapi.com/api/location/3'),
(3, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(4, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(5, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(6, 'Abadango', 'https://rickandmortyapi.com/api/location/2'),
(7, 'Testicle Monster Dimension', 'https://rickandmortyapi.com/api/location/21'),
(8, 'Citadel of Ricks', 'https://rickandmortyapi.com/api/location/3'),
(9, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(10, 'Worldender\s lair', 'https://rickandmortyapi.com/api/location/4'),
(11, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(12, 'Anatomy Park', 'https://rickandmortyapi.com/api/location/5'),
(13, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(14, 'Citadel of Ricks', 'https://rickandmortyapi.com/api/location/3'),
(15, 'Citadel of Ricks', 'https://rickandmortyapi.com/api/location/3'),
(16, 'Earth (Replacement Dimension)', 'https://rickandmortyapi.com/api/location/20'),
(17, 'Anatomy Park', 'https://rickandmortyapi.com/api/location/5'),
(18, 'Citadel of Ricks', 'https://rickandmortyapi.com/api/location/3'),
(19, 'unknown', ''),
(20, 'Interdimensional Cable', 'https://rickandmortyapi.com/api/location/6');
```
