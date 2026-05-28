package ecommerce.util;

import ecommerce.exception.ErrorStockInsuficiente;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Validador {
    public static void valCampTex(String campo, String msgErr){ // Valida que el campo no esté vacío.
        if(campo == null || campo.trim().isEmpty()){ // Si el campo es nulo o no se ingresó nada.
            throw new IllegalArgumentException(msgErr);
        }
    }
    

    public static void valUrl(String url, String msgErr){ // Valida la url de almacenamiento.
        if(!(url.matches("^/uploads/img/.+\\.(png|jpg|jpeg)$"))){
            throw new IllegalArgumentException(msgErr);
        }
    }

    public static boolean valFecha(String fecha){ // Valida el formato de la fecha.
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        try {
            LocalDate.parse(fecha, formato);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void valAnio(String anio, String msgErr){ // Valida el año.
        if(!(valFecha(anio))){
            throw new IllegalArgumentException(msgErr);
        }
    }
    
    public static void valTexto(String texto, String msgErr){ // Valida el texto.
        if(!(texto.matches("^[0-9a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$"))){
            throw new IllegalArgumentException(msgErr);
        }
    }

    public static void valPrecio(double precio, String msgErr){ // Valida el precio
        if(precio < 0){
            throw new IllegalArgumentException(msgErr);
        }
    }
 
    public static void valStock(int stock, String msgErr){ // Valida el stock.
        if(stock < 0){
            throw new ErrorStockInsuficiente(msgErr);
        }
    }

    public static void valDuracion(String tiempo, String msgErr){
        if(!tiempo.matches("^[0-5][0-9]:[0-5][0-9]$")){
            throw new IllegalArgumentException(msgErr);
        }
    }

   // Lectur segura desde consola.

   public static int leeEntero(Scanner sc, String msg){ // controla el ingreso de un entero
        while(true){ // Loop infinito.
            System.out.print(msg);
            try {
                int num = sc.nextInt(); 
                sc.nextLine();
                return num;
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número entero. Intente nuevamente.");
                sc.nextLine(); 
            }
        }
   }

   public static double leeDouble(Scanner sc, String msg){ // Controla el ingreso de un decimal.
        while(true){
            System.out.print(msg);
            try {
                double num = sc.nextDouble();
                sc.nextLine();
                return num;
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número decimal (utilice como o punto). Intente nuevamente.");
                sc.nextLine();
            }
        }
   }

   public static String leeTexto(Scanner sc, String msg){ // Controla el ingreso de texto.
        System.out.print(msg);
        return sc.nextLine();
    }
}
