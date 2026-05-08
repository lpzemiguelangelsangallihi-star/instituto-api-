# API Estructuras de Datos - Spring Boot

Proyecto realizado en Java y Spring Boot para la materia Estructuras de Datos.

## Tecnologías usadas

- Java 17
- Spring Boot
- Maven
- Git
- GitHub

---

# Funcionalidades

## Parte 1 - Arreglo Unidimensional

Sistema de calificaciones usando un arreglo de 110 posiciones.

### Endpoints

Agregar nota:

```bash
/notas/agregar?valor=90
```

Mostrar notas:

```bash
/notas
```

Promedio:

```bash
/notas/promedio
```

Nota máxima:

```bash
/notas/max
```

Nota mínima:

```bash
/notas/min
```

---

## Parte 2 - Aula (Matriz 5x15)

Administración de asientos usando arreglos bidimensionales.

### Endpoints

Mostrar aula:

```bash
/aula
```

Ocupar asiento:

```bash
/aula/ocupar?fila=1&columna=2
```

Liberar asiento:

```bash
/aula/liberar?fila=1&columna=2
```

Mostrar ocupados:

```bash
/aula/ocupados
```

---

## Parte 3 - Lista Enlazada

Gestión de estudiantes usando listas enlazadas.

### Endpoints

Agregar estudiante:

```bash
/estudiantes/agregar?nombre=Ana&puntaje=95&id=1
```

Mostrar estudiantes:

```bash
/estudiantes
```

Buscar estudiante:

```bash
/estudiantes/buscar/Juan
```

Mostrar ordenados:

```bash
/estudiantes/ordenados
```

---

# Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA
2. Ejecutar ApiApplication.java
3. Abrir navegador
4. Probar endpoints usando localhost:8080

Ejemplo:

```bash
http://localhost:8080/notas/agregar?valor=90-

# Autor

Proyecto realizado para evaluación de Estructuras de Datos.
