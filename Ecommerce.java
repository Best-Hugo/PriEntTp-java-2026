import java.util.ArrayList;
import java.util.Scanner;

public class Ecommerce {
    public static void main(String[]args){
        ArrayList<String> listaProductos = new ArrayList<>(); // Define el contenedor de productos.
        Scanner sc = new  Scanner(System.in); // Crea objeto para leer el buffer.
        String producto = ""; // Almacena temporalmente el producto ingresado recientemente.
        do{    
            System.out.println("Ingrese un producto u oprima 's' para salir");
            producto = sc.nextLine();
            //System.out.println("Ingresó: " + producto);
            producto = producto.trim(); // Limpia los espacios en blanco.
            //System.out.println(!(producto.equals("s") || producto.equals("S")));
            
            if(producto.isEmpty()){ // Si no se ingresó nada.
                System.out.println("No ingresó ningún producto.");
            }else if(!(producto.equals("s") || producto.equals("S"))){
                //System.out.println("ahora trata el texto.");
                producto = formatearTexto(producto);
                
                listaProductos.add(producto);
                //System.out.println(listaProductos);
            }
        }while(!(producto.equals("s") || producto.equals("S"))); // Hasta que se ingrese una 's' o 'S'. Recorre el loop hasta que se haga falso.

        //System.out.println(listaProductos);
        System.out.println("Finalizo el programa.");
        
        //Muestra el listado de productos.
        if(!listaProductos.isEmpty()){
            for(int i=0; i<listaProductos.size(); i++){
                System.out.println(listaProductos.get(i));
            }
        }
            
    }


    /* Métodos de la clase */
    public static String formatearTexto(String texto){ // Le da un formato pascal case a toda la frase.
        texto = texto.toLowerCase(); // Convierte todo el texto en minúsculas.
        String[] palabras = texto.split(" "); // Obtenemos todas las palabras en un array de String.
        StringBuilder sb = new StringBuilder(); // Objeto para concatenar textos.
        for(int i= 0; i< palabras.length; i ++){
            String letra = palabras[i].substring(0,1).toUpperCase(); // Toma el primer caracter y lo convierte a mayucula.
            String resto = palabras[i].substring(1); // Obtiene el resto de la palabra.
            sb.append(letra).append(resto); // Vuelve a armar la palabra.
            if(i < palabras.length-1){ //Si hay más palabras.
                sb.append(" "); // Le agrega un separador.
            }
        }
        return sb.toString(); // Retorna el objeto como un string.
    }
}

