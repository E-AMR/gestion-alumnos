# Gestor de Alumnos

Aplicación de consola en Java para gestionar alumnos mediante operaciones CRUD y persistencia en archivos `.txt` y `.json`.

## Funcionalidades

- Registrar alumnos
- Listar todos los alumnos
- Buscar alumnos por nombre
- Eliminar alumnos por nombre
- Exportar los datos a JSON
- Importar datos JSON añadiéndolos o reemplazando el registro existente

## Tecnologías

- Java 21
- Maven
- Jackson Databind

## Arquitectura

- `model`: entidades del dominio
- `repository`: persistencia en archivos TXT y JSON
- `service`: casos de uso y coordinación
- `Main`: interfaz de consola

## Requisitos

- JDK 21
- Maven 3.9 o superior

## Ejecución

```bash
mvn clean compile
mvn exec:java
```

Desde VS Code, el proyecto también puede iniciarse con la configuración `Gestion Alumnos`.

Los datos se mantienen en `datos/alumnos.txt`.

## Ejemplo de almacenamiento

```text
Mario;21;DAM
Laura;23;DAW
```

## Proyecto académico

Desarrollado como proyecto del módulo Acceso a Datos del CFGS Desarrollo de Aplicaciones Multiplataforma en CESUR.

