# Sistema de Inventario JDBC

Proyecto desarrollado para la evidencia **GA7-220501096-AA2-EV01 - Codificacion de modulos del software**.

El modulo permite gestionar productos de inventario desde consola y realiza operaciones CRUD con una base de datos H2 embebida mediante JDBC.

## Funcionalidades

- Registrar productos.
- Consultar productos por identificador.
- Listar productos registrados.
- Actualizar informacion de productos.
- Eliminar productos.
- Crear automaticamente la tabla requerida al iniciar la aplicacion.

## Tecnologias usadas

- Java 17.
- Maven.
- JDBC.
- H2 Database.
- JUnit 5.
- Git para control de versiones.

## Estructura principal

```text
src/main/java/com/sena/inventario
├── app        -> Menu principal de consola
├── config     -> Conexion e inicializacion de base de datos
├── dao        -> Acceso a datos con JDBC
├── exception  -> Excepciones de negocio y persistencia
├── model      -> Entidad Producto
├── service    -> Validaciones y reglas del modulo
└── util       -> Lectura de datos por consola
```

## Ejecucion

Desde la carpeta del proyecto:

```bash
mvn clean package
java -jar target/sistema-inventario-jdbc-1.0.0.jar
```

La base de datos se crea en la carpeta `data/` cuando se ejecuta la aplicacion.

## Pruebas

```bash
mvn test
```

## Configuracion de base de datos

La configuracion predeterminada esta en `src/main/resources/database.properties`.
Tambien se puede cambiar con propiedades del sistema:

```bash
java -Ddb.url=jdbc:h2:./data/inventario -Ddb.user=sa -Ddb.password= -jar target/sistema-inventario-jdbc-1.0.0.jar
```

## Estandares de codificacion aplicados

- Paquetes en minuscula: `com.sena.inventario`.
- Clases en PascalCase: `ProductoService`, `ProductoJdbcDao`.
- Metodos y variables en camelCase: `registrarProducto`, `productoDao`.
- Separacion por capas: aplicacion, servicio, DAO, modelo y configuracion.
- Uso de `PreparedStatement` para ejecutar consultas parametrizadas.
