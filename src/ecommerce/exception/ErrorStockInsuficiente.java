package ecommerce.exception;

public class ErrorStockInsuficiente extends RuntimeException {
    public ErrorStockInsuficiente(String mensaje){
        super(mensaje); // Invoca al constructor de la super clase.
    }
}
