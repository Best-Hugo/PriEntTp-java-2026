package ecommerce.model;

import java.util.List;

public class Disco { // Represnta a un disco.
    // Proiedades del disco

    private int id;
    private String titulo;
    private String imgFront;
    private String imgBack;
    private String imgDisc;
    private String productor;
    private String grupo;
    private String anio;
    private List<Tema> temas;
    private String descripcion;
    private double precio;
    private int stock;
    private String categoria;

    // Métodos del disco.
    public Disco(){
        // Constructor sin valores.
    }

    public Disco(String titulo, String imgFront, String imgBack, String imgDisc, String productor, String grupo, String anio, List<Tema> temas, String descripcion, double precio, int stock, String categoria){
        this.titulo = titulo;
        this.imgFront = imgFront;
        this.imgBack = imgBack;
        this.imgDisc = imgDisc;
        this.productor = productor;
        this.grupo = grupo;
        this.anio = anio;
        for(Tema tema : temas){
            temas.add(tema);
        }
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }

    public String getTitulo(){
        return this.titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getImgFront(){
        return this.imgFront;
    }
    public void setImgFront(String imgFront){
        this.imgFront = imgFront;
    }

    public String getImgBack(){
        return this.imgBack;
    }
    public void setImgBack(String imgBack){
        this.imgBack = imgBack;
    }

    public String getImgDisc(){
        return this.imgDisc;
    }
    public void setImgDisc(String imgDisc){
        this.imgDisc = imgDisc;
    }

    public String getProductor(){
        return this.productor;
    }
    public void setProductor(String productor){
        this.productor = productor;
    }

    public String getGrupo(){
        return this.grupo;
    }
    public void setGrupo(String grupo){
        this.grupo = grupo;
    }

    public String getAnio(){
        return this.anio;
    }
    public void setAnio(String anio){
        this.anio = anio;
    }

    public List<Tema> getTemas(){
        return this.temas;
    }
    public void setTemas(List<Tema> temas){
        this.temas = temas;
    }

    public String getDescripcion(){
        return this.descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public double getPrecio(){
        return this.precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }

    public int getStock(){
        return this.stock;
    }
    public void setStock(int stock){
        this.stock = stock;
    }

    public String getCategoria(){
        return this.categoria;
    }
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }

    @Override
    public String toString(){
        return  "ID: " + this.id +
                " | " + this.titulo +
                " | Tapa: " + this.imgFront +
                " | Contratapa: " + this.imgBack +
                " | Disco: " + this.imgDisc +
                " | Productor: " + this.productor +
                " | Grupo: " + this.grupo +
                " | Edición: " + this.anio +
                " | Temas: " + this.temas +
                " | Descripción: " + this.descripcion +
                " | $" + this.precio +
                " | Stock: " + this.stock +
                " | Categoría: " + this.categoria;
    }
}
