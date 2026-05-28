package ecommerce.service;

import ecommerce.exception.ErrorDiscoNoExiste;
import ecommerce.model.Disco;
import ecommerce.util.Validador;

import java.util.ArrayList;
import java.util.List;

public class DiscoService {
    // Propiedades de los servicios
    private List<Disco> discos = new ArrayList<>(); // Almacena la lista de discos.
    private static int contId = 1;

    // CRUD

    public Disco guardar(Disco disc){ // Crea un nuevo disco.
        Validador.valCampTex(disc.getTitulo(), "El campo Título no puede estar vacío");
        Validador.valTexto(disc.getTitulo(), "No se permiten caracteres especiales.");

        Validador.valCampTex(disc.getImgFront(), "Deve ingresar la tapa del disco.");
        Validador.valUrl(disc.getImgFront(), "Debe ingresar una imagen permitida, png, jpg o jpeg.");
        Validador.valCampTex(disc.getImgBack(), "Deve ingresar la contra tapa del disco.");
        Validador.valUrl(disc.getImgBack(), "Debe ingresar una imagen permitida, png, jpg o jpeg.");
        Validador.valCampTex(disc.getImgDisc(), "Deve ingresar la imagen del disco.");
        Validador.valUrl(disc.getImgDisc(), "Debe ingresar una imagen permitida, png, jpg o jpeg.");

        Validador.valCampTex(disc.getProductor(), "El campo Productor no puede estar vacío");
        Validador.valTexto(disc.getProductor(), "No se permiten caracteres especiales.");
        
        Validador.valCampTex(disc.getGrupo(), "El campo Grupo no puede estar vacío");
        Validador.valTexto(disc.getGrupo(), "No se permiten caracteres especiales.");

        Validador.valCampTex(disc.getAnio(), "El campo Año no puede estar vacío");
        Validador.valAnio(disc.getAnio(), "Formato de fecha incorrecto, debe ser del tipo dd/mm/yyyy.");
        
        Validador.valCampTex(disc.getDescripcion(), "El campo Descripción no puede estar vacío");
        Validador.valTexto(disc.getDescripcion(), "No se permiten caracteres especiales.");
        
        Validador.valPrecio(disc.getPrecio(), "No se permiten números negativos o nulos. Debe ingresar un número decimal.");

        Validador.valStock(disc.getStock(), "No se permiten números negativos. Debe ingresar un número entero.");

        Validador.valCampTex(disc.getCategoria(), "El campo Categoría no puede estar vacío");
        Validador.valTexto(disc.getCategoria(), "No se permiten caracteres especiales.");
        
        disc.setId(contId); // Asigna un id
        contId++; // Incrementa el id.

        discos.add(disc); // Almacena el nuevo disco en la B.D.
        return disc; // Retorna el nuevo disco creado.
    }

    public List<Disco> listarTodos(){
        return discos; // retorna toda la lista de discos.
    }

    public Disco obtenerXid(int id){
        for(Disco disc : discos){ // Recorre toda la lista de discos.
            if(disc.getId() == id){ // Cuando encuentra el disco por su id
                return disc; // retorna dicho disco.
            }
        }
        throw new ErrorDiscoNoExiste("No se encontró el discon con id: " + id);
    }

    public Disco actualizar(int id, Disco datos){
        Disco disc = obtenerXid(id); // Obtiene el disco por su id.

        // Validamos los campos.
        Validador.valCampTex(datos.getTitulo(), "El campo Título no puede estar vacío");
        Validador.valTexto(datos.getTitulo(), "No se permiten caracteres especiales.");

        Validador.valCampTex(datos.getImgFront(), "Deve ingresar la tapa del disco.");
        Validador.valUrl(datos.getImgFront(), "Debe ingresar una imagen permitida, png, jpg o jpeg.");
        Validador.valCampTex(datos.getImgBack(), "Deve ingresar la contra tapa del disco.");
        Validador.valUrl(datos.getImgBack(), "Debe ingresar una imagen permitida, png, jpg o jpeg.");
        Validador.valCampTex(datos.getImgDisc(), "Deve ingresar la imagen del disco.");
        Validador.valUrl(datos.getImgDisc(), "Debe ingresar una imagen permitida, png, jpg o jpeg.");

        Validador.valCampTex(datos.getProductor(), "El campo Productor no puede estar vacío");
        Validador.valTexto(datos.getProductor(), "No se permiten caracteres especiales.");
        
        Validador.valCampTex(datos.getGrupo(), "El campo Grupo no puede estar vacío");
        Validador.valTexto(datos.getGrupo(), "No se permiten caracteres especiales.");

        Validador.valCampTex(datos.getAnio(), "El campo Año no puede estar vacío");
        Validador.valAnio(datos.getAnio(), "Formato de fecha incorrecto, debe ser del tipo dd/mm/yyyy.");
        
        Validador.valCampTex(datos.getDescripcion(), "El campo Descripción no puede estar vacío");
        Validador.valTexto(datos.getDescripcion(), "No se permiten caracteres especiales.");
        
        Validador.valPrecio(datos.getPrecio(), "No se permiten números negativos o nulos. Debe ingresar un número decimal.");

        Validador.valStock(datos.getStock(), "No se permiten números negativos. Debe ingresar un número entero.");

        Validador.valCampTex(datos.getCategoria(), "El campo Categoría no puede estar vacío");
        Validador.valTexto(datos.getCategoria(), "No se permiten caracteres especiales.");
        
        // Actualiza los datos del disco en cuestión.
        disc.setTitulo(datos.getTitulo());
        disc.setImgFront(datos.getImgFront());
        disc.setImgBack(datos.getImgBack());
        disc.setImgDisc(datos.getImgDisc());
        disc.setProductor(datos.getProductor());
        disc.setGrupo(datos.getGrupo());
        disc.setAnio(datos.getAnio());
        disc.setDescripcion(datos.getDescripcion());
        dis.setPrecio(datos.getPrecio());
        disc.setStock(datos.getStock());
        disc.setCategoria(datos.getCategoria());

        return disc;
    }

    public void eliminar(int id){
        Disco disc = obtenerXid(id); // Busca el disco por id.
        discos.remove(disc); // Elimina de la lista dicho disco.
    }

}
