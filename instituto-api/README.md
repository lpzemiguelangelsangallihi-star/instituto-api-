# Instituto API - Estructuras de Datos con Java y Spring Boot

API REST desarrollada con Spring Boot que implementa estructuras de datos fundamentales: arreglos unidimensionales, arreglos bidimensionales, listas enlazadas y algoritmos de ordenamiento.

---

## Tecnologías

- Java 17
- Spring Boot 3.2.0
- Maven

---

## Estructura del Proyecto

```
src/main/java/com/instituto/api/
 ├── InstitutoApiApplication.java     # Clase principal
 ├── controller/
 │   ├── CalificacionesController.java  # Parte 1: Arreglo unidimensional
 │   ├── AulaController.java            # Parte 2: Arreglo bidimensional
 │   └── EstudiantesController.java     # Parte 3: Lista enlazada
 ├── model/
 │   └── Estudiante.java                # Modelo de estudiante
 ├── service/
 │   ├── CalificacionesService.java     # Lógica de calificaciones
 │   ├── AulaService.java               # Lógica del aula
 │   └── EstudiantesService.java        # Lógica de estudiantes
 └── estructuras/
     ├── Nodo.java                      # Nodo de lista enlazada
     └── ListaEstudiantes.java          # Lista enlazada + Bubble Sort
```

---

## Cómo ejecutar el proyecto

### Requisitos
- JDK 17 o superior
- Maven 3.6+

### Con IntelliJ IDEA

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/TU_USUARIO/instituto-api.git
   ```
2. Abrir IntelliJ IDEA → `File > Open` → seleccionar la carpeta `instituto-api`
3. Esperar que Maven descargue las dependencias
4. Ejecutar `InstitutoApiApplication.java` (botón ▶ verde)
5. La API estará disponible en: `http://localhost:8080`

### Con Maven en terminal

```bash
cd instituto-api
mvn spring-boot:run
```

---

## Endpoints y ejemplos de uso

### PARTE 1 — Calificaciones (Arreglo Unidimensional, 110 posiciones)

| Endpoint | Descripción |
|---|---|
| `GET /notas/agregar?valor=90` | Agregar calificación |
| `GET /notas` | Mostrar todas las calificaciones |
| `GET /notas/promedio` | Calcular promedio |
| `GET /notas/max` | Notas mayores a 10 |
| `GET /notas/min` | Notas menores a 5 |

**Ejemplos:**
```
http://localhost:8080/notas/agregar?valor=85
http://localhost:8080/notas/agregar?valor=3
http://localhost:8080/notas/agregar?valor=7
http://localhost:8080/notas
http://localhost:8080/notas/promedio
http://localhost:8080/notas/max
http://localhost:8080/notas/min
```

---

### PARTE 2 — Aula (Arreglo Bidimensional 5x15)

| Endpoint | Descripción |
|---|---|
| `GET /aula` | Mostrar matriz completa |
| `GET /aula/ocupados` | Cantidad de asientos ocupados |
| `GET /aula/ocupar?fila=1&columna=2` | Ocupar asiento |
| `GET /aula/liberar?fila=1&columna=2` | Liberar asiento |

**Ejemplos:**
```
http://localhost:8080/aula/ocupar?fila=0&columna=0
http://localhost:8080/aula/ocupar?fila=2&columna=3
http://localhost:8080/aula/liberar?fila=0&columna=0
http://localhost:8080/aula
http://localhost:8080/aula/ocupados
```

> Filas válidas: 0-4 | Columnas válidas: 0-14

---

### PARTE 3 — Estudiantes (Lista Enlazada + Bubble Sort)

| Endpoint | Descripción |
|---|---|
| `GET /estudiantes/agregar?nombre=Ana&puntaje=95&id=1` | Agregar estudiante |
| `GET /estudiantes` | Mostrar todos los estudiantes |
| `GET /estudiantes/ordenados` | Aprobados ordenados por puntaje (mayor a menor) |
| `GET /estudiantes/buscar/{nombre}` | Buscar estudiante por nombre |

**Ejemplos:**
```
http://localhost:8080/estudiantes/agregar?id=1&nombre=Ana&puntaje=95
http://localhost:8080/estudiantes/agregar?id=2&nombre=Juan&puntaje=40
http://localhost:8080/estudiantes/agregar?id=3&nombre=Maria&puntaje=72
http://localhost:8080/estudiantes
http://localhost:8080/estudiantes/ordenados
http://localhost:8080/estudiantes/buscar/Ana
```

> Puntaje de aprobación: 51 o superior

---

## Estructuras de Datos implementadas

- **Arreglo Unidimensional**: `int[110]` para calificaciones
- **Arreglo Bidimensional**: `int[5][15]` para asientos del aula
- **Lista Enlazada Simple**: con clases `Nodo` y `ListaEstudiantes`
- **Bubble Sort**: algoritmo de ordenamiento de mayor a menor puntaje

---

## Autor

Proyecto desarrollado para el Hito 3 — Estructuras de Datos con Java y Spring Boot.
