# Artefactos base del modulo

Este documento resume los artefactos usados como referencia para la codificacion del modulo.

## Modulo seleccionado

Gestion de inventario de productos.

## Historias de usuario

| Codigo | Historia | Criterio de aceptacion |
| --- | --- | --- |
| HU-01 | Como administrador quiero registrar productos para controlar el inventario disponible. | El sistema solicita nombre, descripcion, cantidad, precio y categoria, y almacena el producto en la base de datos. |
| HU-02 | Como administrador quiero consultar productos para revisar la informacion almacenada. | El sistema permite listar todos los productos y consultar un producto por ID. |
| HU-03 | Como administrador quiero actualizar productos para corregir o ajustar datos del inventario. | El sistema permite modificar nombre, descripcion, cantidad, precio y categoria de un producto existente. |
| HU-04 | Como administrador quiero eliminar productos para retirar registros que ya no aplican. | El sistema solicita confirmacion y elimina el producto seleccionado. |

## Casos de uso

| Caso de uso | Actor | Flujo principal |
| --- | --- | --- |
| Registrar producto | Administrador | Ingresa los datos del producto, el sistema valida y guarda el registro. |
| Consultar producto | Administrador | Ingresa el ID o solicita listado general, el sistema muestra la informacion. |
| Actualizar producto | Administrador | Selecciona el producto, modifica campos y el sistema actualiza la base de datos. |
| Eliminar producto | Administrador | Selecciona el producto, confirma la accion y el sistema elimina el registro. |

## Clases principales

| Clase | Responsabilidad |
| --- | --- |
| `AplicacionInventario` | Presenta el menu y coordina la interaccion con el usuario. |
| `Producto` | Representa la entidad del dominio. |
| `ProductoService` | Valida datos y expone operaciones del modulo. |
| `ProductoDao` | Define el contrato de persistencia. |
| `ProductoJdbcDao` | Implementa el CRUD usando JDBC. |
| `ConexionBaseDatos` | Centraliza la obtencion de conexiones JDBC. |
| `InicializadorBaseDatos` | Ejecuta el script SQL de creacion de tablas. |

## Modelo de datos

Tabla: `productos`

| Campo | Tipo | Regla |
| --- | --- | --- |
| `id` | BIGINT | Llave primaria autogenerada. |
| `nombre` | VARCHAR(80) | Obligatorio. |
| `descripcion` | VARCHAR(255) | Obligatorio. |
| `cantidad` | INT | Mayor o igual a cero. |
| `precio` | DECIMAL(12,2) | Mayor o igual a cero. |
| `categoria` | VARCHAR(60) | Obligatorio. |
| `fecha_creacion` | TIMESTAMP | Fecha automatica de registro. |
