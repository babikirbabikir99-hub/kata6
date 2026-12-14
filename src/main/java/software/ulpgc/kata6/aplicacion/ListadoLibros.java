package software.ulpgc.kata6.aplicacion;

import software.ulpgc.kata6.dominio.Libro;

import java.util.List;

public final class ListadoLibros {
    private final LibroRepository repositorio;

    public ListadoLibros(LibroRepository repositorio) {
        this.repositorio = repositorio;
    }

    public List<Libro> ejecutar(Integer desde) {
        return repositorio.listar(desde);
    }
}