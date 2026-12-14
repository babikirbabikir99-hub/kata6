package software.ulpgc.kata6.aplicacion;

import software.ulpgc.kata6.dominio.Libro;

import java.util.List;

public interface LibroRepository {
    List<Libro> listar(Integer desde);
}