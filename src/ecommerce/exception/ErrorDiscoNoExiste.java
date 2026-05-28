package ecommerce.exception;

// Excepción que se lanza cuando no se encuentra el disco solicitado (id).
public class ErrorDiscoNoExiste extends RuntimeException {
    public ErrorDiscoNoExiste(String mensaje){
        super(mensaje); // Invoca al constructor de la clase padre.
    }
}
