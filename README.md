# Kata 6 · Persistencia con SQLite

Aplicación Java que consulta un catálogo de libros. El caso de uso depende
del puerto `LibroRepository`. `Main` elige entre un adaptador SQLite y uno
en memoria.

## Compilar y ejecutar

El proyecto usa Java 21, Maven y SQLite JDBC de Xerial 3.51.3.0.
Abre `pom.xml` en IntelliJ, selecciona el JDK 21 y ejecuta `package`
desde Maven → Lifecycle. También puedes compilar con `mvn package`.

Ejecuta `Main.java` con el directorio de trabajo en la raíz del proyecto.
En **Edit Configurations → Main → Program arguments** usa:

| Argumentos | Resultado |
| --- | --- |
| `--inicializar` | Crea `catalogo.db` con `src/main/resources/catalogo.sql`. |
| Campo vacío | Consulta el catálogo desde SQLite. |
| `--memoria` | Consulta los mismos datos desde el adaptador en memoria. |
| `--desde 2020` | Consulta SQLite y muestra los libros publicados desde 2020. |
| `--memoria --desde 2020` | Aplica el mismo filtro al catálogo en memoria. |
| `--desde abc` | Muestra un mensaje de error y termina con código `2`. |

## Clases principales

- `Libro` representa un libro con identificador, título y año.
- `LibroRepository` es el puerto de salida.
- `ListadoLibros` consulta el catálogo mediante ese puerto.
- `SqliteLibroRepository` ejecuta la consulta, transforma las filas del
  `ResultSet` en objetos `Libro` y cierra los recursos.
- `MemoriaLibroRepository` implementa el mismo puerto con una lista.
- `InicializarBase` ejecuta el script SQL para preparar los datos.
- `Main` elige el adaptador y muestra el resultado o el error en consola.

## Verificación manual

1. Ejecuta con `--inicializar`. Después deja los argumentos vacíos
   y ejecuta otra vez para consultar SQLite.
2. Ejecuta con `--memoria`. Compara el resultado con el de SQLite.
3. Renombra `catalogo.db` a `catalogo-prueba.db` y ejecuta con el campo
   vacío. Debe aparecer «No se pudo leer la base SQLite» y código de
   salida `1`. Restaura el nombre `catalogo.db` y vuelve a ejecutar.

Los dos adaptadores deben producir esta salida:

```text
1. La torre (2018)
2. Órbitas (2020)
3. El jardín (2022)
Total: 3
```

La consulta abre la base en modo de solo lectura. Si falta `catalogo.db`,
el programa comunica el error y la inicialización queda como un paso explícito.

## Repeticiones

- **Día 1.** Implementé la consulta del catálogo con SQLite y con memoria
  mediante un puerto común.
- **Día 2.** Ordené el catálogo por título. Comprobé que SQLite y memoria
  muestran El jardín, La torre y Órbitas en el mismo orden.
- **Día 3.** Añadí `--desde` para filtrar los libros por año de publicación
  con SQLite y con memoria. Comprobé que `--desde 2020` devuelve dos libros
  y que un año inválido termina con código `2`.

## Vídeo explicativo

[Ver la defensa de la Kata 6](https://youtu.be/Y9yQ7VMlJcw)