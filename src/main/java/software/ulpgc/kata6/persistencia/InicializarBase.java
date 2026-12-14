package software.ulpgc.kata6.persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class InicializarBase {
    public void crear(Path archivo) throws IOException, SQLException {
        String sql;
        try (var recurso = InicializarBase.class.getResourceAsStream("/catalogo.sql")) {
            if (recurso == null) {
                throw new IOException("No se encontró el recurso catalogo.sql.");
            }
            sql = new String(recurso.readAllBytes(), StandardCharsets.UTF_8);
        }

        String url = "jdbc:sqlite:" + archivo.toUri().toASCIIString() + "?mode=rwc";
        try (var conexion = DriverManager.getConnection(url);
             var sentencia = conexion.createStatement()) {
            conexion.setAutoCommit(false);
            try {
                for (String instruccion : sql.split(";")) {
                    if (!instruccion.isBlank()) {
                        sentencia.executeUpdate(instruccion);
                    }
                }
                conexion.commit();
            } catch (SQLException error) {
                try {
                    conexion.rollback();
                } catch (SQLException falloDeRollback) {
                    error.addSuppressed(falloDeRollback);
                }
                throw error;
            }
        }
    }
}