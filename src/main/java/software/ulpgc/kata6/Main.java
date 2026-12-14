package software.ulpgc.kata6;

import software.ulpgc.kata6.aplicacion.AccesoCatalogoException;
import software.ulpgc.kata6.aplicacion.LibroRepository;
import software.ulpgc.kata6.aplicacion.ListadoLibros;
import software.ulpgc.kata6.dominio.Libro;
import software.ulpgc.kata6.persistencia.InicializarBase;
import software.ulpgc.kata6.persistencia.MemoriaLibroRepository;
import software.ulpgc.kata6.persistencia.SqliteLibroRepository;

import java.io.IOException;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.sql.SQLException;

public final class Main {
    private static final Path BASE = Path.of("catalogo.db");

    public static void main(String[] args) {
        try {
            ejecutar(args);
        } catch (AccesoCatalogoException error) {
            System.err.println(error.getMessage());
            System.err.println(error.getCause().getMessage());
            System.exit(1);
        } catch (IOException | SQLException error) {
            System.err.println("No se pudo inicializar la base SQLite. " + error.getMessage());
            System.exit(1);
        } catch (InvalidPathException error) {
            System.err.println("Ruta inválida. " + error.getInput());
            System.exit(2);
        }
    }

    private static void ejecutar(String[] args) throws IOException, SQLException {
        if (args.length > 1) {
            System.err.println("Uso: Main [--inicializar | --memoria | ruta.db]");
            System.exit(2);
            return;
        }

        String opcion = args.length == 0 ? "" : args[0];
        if (opcion.equals("--inicializar")) {
            new InicializarBase().crear(BASE);
            System.out.println("Base preparada en " + BASE);
            return;
        }

        LibroRepository repositorio = switch (opcion) {
            case "--memoria" -> new MemoriaLibroRepository();
            case "" -> new SqliteLibroRepository(BASE);
            default -> new SqliteLibroRepository(Path.of(opcion));
        };

        var libros = new ListadoLibros(repositorio).ejecutar();
        for (Libro libro : libros) {
            System.out.printf("%d. %s (%d)%n", libro.id(), libro.titulo(), libro.anio());
        }
        System.out.println("Total: " + libros.size());
    }
}