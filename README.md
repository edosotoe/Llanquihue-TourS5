# Llanquihue Tour App - Sistema de Gestión

## Descripción
Sistema de gestión de tours para la agencia "Llanquihue Tour" de la Region de Los Lagos, Chile. 
La aplicación lee un archivo de texto (tours.txt) con los datos de los tours disponibles y los almacena en un ArrayList.
Actualización 22/06: Siguiendo la arquitectura por capas, incorpora una capa de servicio a través de la cual se realizan operaciones de filtrado y búsqueda (Muestra el catálogo completo de tours, filtro por capacidad, tour más económico y filtro por tipo gastronomico).
Además permite registrar clientes con sus datos de contacto y dirección. Se puede observar relaciones entre clases de Composicion y Herencia

## Estructura del Proyecto
```
src/
|__ ui/
|   |__ Main.java
|__ model/
|   |__ Tour.java
|   |__ Direccion.java
|   |__ Persona.java
|   |__ Cliente.java
|__ service/
|   |__ ServicioTour.java
|__ data/
|   |__ GestorDatos.java
|__ resources/
|   |__ tours.txt
```

## Instrucciones para compilar y ejecutar

1. Clonar o descargar el repositorio desde GitHub
2. Abrir el proyecto en el IDE (NetBeans)
3. Verificar que el archivo "tours.txt" se encuentra en la carpeta src/resources
4. Ejecutar el archivo Main.java con el botón "Run" o "Shift + F6"

## Autor del Proyecto

**Nombre completo** | Eduardo Soto Estrada |
**Carrera** | Desarrollo de Aplicaciones |
**Sede** | Online |
**Fecha de entrega** | 22/06/2026 |
