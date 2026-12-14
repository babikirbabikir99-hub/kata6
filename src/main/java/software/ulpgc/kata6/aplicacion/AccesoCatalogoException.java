package software.ulpgc.kata6.aplicacion;

public final class AccesoCatalogoException extends RuntimeException {
    public AccesoCatalogoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}