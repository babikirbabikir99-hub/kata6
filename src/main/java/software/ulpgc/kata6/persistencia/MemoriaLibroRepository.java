package software.ulpgc.kata6.persistencia;

import software.ulpgc.kata6.aplicacion.LibroRepository;
import software.ulpgc.kata6.dominio.Libro;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public final class MemoriaLibroRepository implements LibroRepository {
    @Override
    public List<Libro> listar(Integer desde) {
        return Stream.of(
                        new Libro(1, "La torre", 2018),
                        new Libro(2, "Órbitas", 2020),
                        new Libro(3, "El jardín", 2022))
                .filter(libro -> desde == null || libro.anio() >= desde)
                .sorted(Comparator.comparing(Libro::titulo).thenComparingInt(Libro::id))
                .toList();
    }
}