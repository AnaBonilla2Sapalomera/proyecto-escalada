# Proyecto Escala

Aplicación de gestión de escuelas, sectores, vías y escaladores desarrollada en Java.

## Descripción

Este proyecto es una herramienta diseñada para gestionar información sobre zonas de escalada. Permite realizar operaciones CRUD sobre los siguientes elementos:

- Escuelas de escalada
- Sectores
- Vías (con sus respectivos largos)
- Escaladores
- Restricciones

## Tecnologías

- **Lenguaje**: Java
- **Base de Datos**: H2 Database
- **Gestor de Dependencias**: Maven
- **Arquitectura**: MVC (Model-View-Controller) con patrón DAO para la persistencia.

## Estructura del Proyecto

- `src/main/java/cat/sapalomera/escalada/`: Código fuente principal.
  - `config/`: Configuración de la base de datos y aplicación.
  - `controller/`: Lógica de control y gestión.
  - `model/`: Entidades del dominio y enumeraciones.
  - `persistence/`: Capa de acceso a datos (DAO).
  - `util/`: Clases de utilidad y validación.
  - `view/`: Interfaz de usuario basada en consola.
- `src/main/resources/`: Scripts SQL para inicialización (`init-db.sql`) y carga de datos (`seed-db.sql`).

## Requisitos Previos

- Java JDK 21 o superior.
- Maven 3.x.

## Ejecución

Existen dos formas de compilar la aplicación:

1\. **Desde la línea de comandos con Maven**:

```sh
mvn clean package
```

2\. **Desde la interfaz de IntelliJ**:

El proyecto incluye una configuración en IntelliJ para generar el archivo `.jar`.

> [!IMPORTANT]
>
> Esta aplicación utiliza una interfaz de línea de comandos (CLI) interactiva.
>
> Por este motivo, se recomienda ejecutar el archivo `.jar` resultante en una terminal de sistema estándar o en la **terminal integrada** de IntelliJ.
>
> Evita usar la consola de "Run" integrada, ya que no gestiona correctamente las funcionalidades de interfaz ni el renderizado de tablas.

> [!NOTE]
>
> Si es la primera vez que ejecuta el programa, puede usar el parámetro `--seed` para añadir un conjunto de datos por defecto.

Para ejecutar la aplicación, utiliza el siguiente comando:

```sh
java -jar target/escalada-1.0-SNAPSHOT.jar
```
