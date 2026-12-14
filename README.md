# Gestor de Alumnos

Aplicación de consola desarrollada en Java para gestionar alumnos mediante una arquitectura de tres capas.

El programa utiliza archivos TXT como almacenamiento principal y archivos JSON como formato de intercambio. Fue ampliado progresivamente desde la versión 1.0 hasta la versión 1.4.

## Tecnologías

- Java 21
- Maven
- Jackson Databind
- Archivos TXT y JSON

## Funcionalidades

- Registrar alumnos.
- Mostrar todos los alumnos registrados.
- Buscar alumnos por nombre completo o parcial.
- Eliminar un alumno por nombre.
- Buscar alumnos por ciclo formativo.
- Modificar los datos de un alumno.
- Exportar todos los alumnos a JSON.
- Exportar únicamente los alumnos de un ciclo a JSON.
- Importar alumnos desde JSON añadiéndolos a los existentes.
- Importar alumnos desde JSON reemplazando los registros actuales.
- Mostrar el total de alumnos, la edad media y los alumnos de mayor y menor edad.

## Arquitectura

- `Main`: muestra el menú, solicita datos mediante `Scanner` y presenta los resultados.
- `AlumnoService`: coordina las operaciones y contiene la lógica de negocio.
- `AlumnoRepository`: realiza la lectura y escritura de los datos almacenados en TXT.
- `AlumnoJsonRepository`: utiliza Jackson para leer y escribir archivos JSON.
- `Alumno`: representa los datos de un alumno.

## Estructura del proyecto

```text
gestion-alumnos/
├── pom.xml
├── README.md
├── datos/
│   ├── alumnos.txt
│   ├── importacion.json
│   └── exportacion.json
└── src/main/java/com/cesur/gestionalumnos/
    ├── Main.java
    ├── model/
    │   └── Alumno.java
    ├── service/
    │   └── AlumnoService.java
    └── repository/
        ├── AlumnoRepository.java
        └── AlumnoJsonRepository.java
```

## Persistencia

El archivo principal es `datos/alumnos.txt`. Cada alumno se guarda en una línea con el siguiente formato:

```text
Ana;20;DAM
Pedro;22;DAW
Lucia;19;DAM
```

La información conserva la persistencia entre ejecuciones. La importación JSON permite añadir nuevos alumnos o reemplazar completamente los registros existentes.

## Requisitos

- JDK 21.
- Maven 3.9 o superior.
- Conexión a Internet durante la primera descarga de las dependencias Maven.

## Ejecución

Desde la raíz del proyecto:

```bash
mvn clean compile
mvn exec:java
```

Para generar el archivo JAR:

```bash
mvn clean package
```

El resultado se encontrará dentro del directorio `target`.

Desde VS Code, el proyecto también puede iniciarse mediante la configuración `Gestion Alumnos`.

## Ejemplo de archivo JSON

```json
[
  {
    "nombre": "Mario",
    "edad": 21,
    "ciclo": "DAM"
  },
  {
    "nombre": "Laura",
    "edad": 23,
    "ciclo": "DAW"
  }
]
```

## Menú principal

```text
===== GESTION DE ALUMNOS =====
1. Registrar alumno
2. Mostrar alumnos
3. Eliminar alumno por nombre
4. Exportar alumnos a JSON
5. Importar alumnos desde JSON
6. Buscar alumnos por ciclo
7. Modificar alumno por nombre
8. Exportar alumnos por ciclo a JSON
9. Mostrar estadísticas
10. Buscar alumnos por nombre
0. Salir
```

## Importación desde JSON

Al seleccionar la opción de importación, se presenta un submenú:

```text
===== IMPORTAR ALUMNOS =====
1. Añadir alumnos a los existentes
2. Reemplazar todos los alumnos
3. Cancelar
```

La sustitución requiere confirmación explícita del usuario antes de modificar los datos actuales.

## Gestión de errores

La aplicación informa de errores relacionados con archivos inexistentes, JSON incorrecto y operaciones de lectura o escritura. Los errores se presentan desde la capa de presentación y permiten continuar utilizando el menú.

## Proyecto académico

Desarrollado como proyecto del módulo Acceso a Datos del CFGS Desarrollo de Aplicaciones Multiplataforma en CESUR.

