# Comparativa de Paradigmas de Programación

## Autor
Fabricio Fernando Baquero López

## Descripción

Este proyecto desarrolla una solución para la gestión de inventario de equipos tecnológicos utilizando Spring Boot. El sistema procesa 10.000 registros de hardware y genera reportes analíticos de disponibilidad y valoración.

## Arquitectura Implementada

- Entity
- DTO
- Service
- Controller
- AI Service

## Problema Algorítmico

El sistema realiza las siguientes operaciones:

1. Filtra equipos comprados en los últimos 5 años.
2. Considera únicamente equipos en estado ACTIVO.
3. Agrupa los equipos por categoría.
4. Calcula el valor total por categoría.
5. Calcula el promedio de precio por categoría.
6. Determina el equipo más caro de cada categoría.

## Implementación Imperativa

La solución imperativa utiliza estructuras tradicionales de programación:

- for
- if
- acumuladores manuales
- HashMap
- ArrayList

### Ventajas

- Fácil de entender para principiantes.
- Permite controlar cada paso del proceso.

### Desventajas

- Mayor cantidad de líneas de código.
- Mayor esfuerzo de mantenimiento.

## Implementación Funcional

La solución funcional utiliza:

- Streams API
- filter()
- groupingBy()
- collect()
- Optional
- max()

### Ventajas

- Código más compacto.
- Mayor legibilidad.
- Menor mantenimiento.
- Mejor expresividad para procesamiento de colecciones.

### Desventajas

- Requiere conocimiento de programación funcional.
- Puede resultar menos intuitiva para desarrolladores principiantes.

## Comparación de Resultados

Ambos paradigmas generan exactamente los mismos resultados:

- Categorías procesadas: Laptop, PC y Servidor.
- Valor total por categoría.
- Promedio de precios.
- Equipo más caro por categoría.

## Conclusiones

1. Ambos paradigmas resuelven correctamente el problema planteado.
2. El paradigma imperativo proporciona un control detallado del flujo de ejecución.
3. El paradigma funcional reduce significativamente la cantidad de código.
4. Java Streams mejora la legibilidad y facilita el mantenimiento.
5. Para aplicaciones empresariales con grandes volúmenes de datos, el paradigma funcional ofrece una solución más moderna y escalable.