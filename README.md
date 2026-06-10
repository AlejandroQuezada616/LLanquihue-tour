# Llanquihue Tour

## Descripción

Llanquihue Tour es una aplicación desarrollada en Java que permite cargar información de tours turísticos desde un archivo de texto (.txt), crear objetos a partir de esos datos y almacenarlos en una colección ArrayList.

La aplicación demuestra el uso de estructuras dinámicas, lectura de archivos, recorrido de colecciones y filtrado de datos según una condición específica.

## Estructura de Carpetas

```text
LlanquihueTourApp
│
├── src
│   ├── model
│   │   └── Tour.java
│   │
│   ├── data
│   │   └── GestorDatos.java
│   │
│   └── ui
│       └── Main.java
│
└── resources
    └── tours.txt
```

## Archivo tours.txt

Ejemplo de contenido:

```text
Isla Huar;Calbuco;1200
Saltos del Petrohue;Puerto Varas;2500
Lago Todos los Santos;Puerto Varas;3000
Frutillar Musical;Frutillar;800
Ruta Gastronomica;Llanquihue;2200
```

## Instrucciones de Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar que el archivo `tours.txt` se encuentre dentro de la carpeta `resources`.
3. Ejecutar la clase `Main.java` ubicada en el paquete `ui`.
4. El programa mostrará:

    * Todos los tours cargados desde el archivo.
    * Los tours filtrados según la condición `precio > 1000`.

## Tecnologías Utilizadas

* Java
* IntelliJ IDEA
* ArrayList
* Lectura de archivos con BufferedReader
