package software.ulpgc.kata6.persistencia;

import software.ulpgc.kata6.aplicacion.AccesoCatalogoException;
import software.ulpgc.kata6.aplicacion.LibroRepository;
import software.ulpgc.kata6.dominio.Libro;

import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public final class SqliteLibroRepository implements LibroRepository {
    private static final String CONSULTA =
            "SELECT id, titulo, anio FROM libros ORDER BY titulo, id";
    private static final String CONSULTA_DESDE =
            "SELECT id, titulo, anio FROM libros WHERE anio >= ? ORDER BY titulo, id";

    private final Path archivo;

    public SqliteLibroRepository(Path archivo) {
        this.archivo = archivo;
    }

    @Override
    public List<Libro> listar(Integer desde) {
        String url = "jdbc:sqlite:" + archivo.toUri().toASCIIString() + "?mode=ro";
        String sql = desde == null ? CONSULTA : CONSULTA_DESDE;

        try (var conexion = DriverManager.getConnection(url);
             var consulta = conexion.prepareStatement(sql)) {
            if (desde != null) {
                consulta.setInt(1, desde);
            }

            try (var filas = consulta.executeQuery()) {
                List<Libro> libros = new ArrayList<>();
                while (filas.next()) {
                    libros.add(new Libro(
                            filas.getInt("id"),
                            filas.getString("titulo"),
                            filas.getInt("anio")));
                }
                return List.copyOf(libros);
            }
        } catch (SQLException error) {
            throw new AccesoCatalogoException(
                    "No se pudo leer la base SQLite " + archivo + ".", error);
        }
    }
}