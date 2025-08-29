# Gestor de Contactos

Una aplicación de escritorio para gestionar contactos desarrollada en Java.

## Funcionalidades

- Agregar nuevos contactos
- Modificar contactos existentes
- Eliminar contactos
- Guardar y cargar contactos desde un archivo

## Requisitos

- Java JDK 8 o superior

## Ejecución

1. Compilar los archivos Java:
javac -d bin src/*.java

2. Ejecutar la aplicación:
java -cp bin ContactManagerGUI

## Uso

1. Para agregar un contacto: complete los campos de nombre y teléfono, luego haga clic en "Agregar".
2. Para modificar un contacto: seleccione un contacto de la lista, realice los cambios y haga clic en "Modificar".
3. Para eliminar un contacto: seleccione un contacto de la lista y haga clic en "Eliminar".

Los contactos se guardan automáticamente en el archivo `contactos.txt` al cerrar la aplicación.