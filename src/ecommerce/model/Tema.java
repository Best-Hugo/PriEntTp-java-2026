package ecommerce.model;

public class Tema {
    // Propiedades del tema
    private int idTema;
    private int track;
    private String nombre; 
    private String duracion;
    private String compositor;
    private String letra;

    // Métodos del tema
    public Tema(int track, String nombre, String duracion, String compositor, String letra){
        this.track = track;
        this.nombre = nombre;
        this.duracion = duracion;
        this.compositor = compositor;
        this.letra = letra;
    }

    public int getIdTema(){
        return this.idTema;
    }
    public void setIdTema(int id){
        this.idTema = id;
    }

    public int getTrack(){
        return this.track;
    }
    public void setTrack(int track){
        this.track = track;
    }

    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nom){
        this.nombre = nom;
    }

    public String getDuracion(){
        return this.duracion;
    }
    public void setDuracion(String duracion){
        this.duracion = duracion;
    }

    public String getCompositor(){
        return this.compositor;
    }
    public void setCompositor(String compositor){
        this.compositor = compositor;
    } 

    public String getLetra(){
        return this.letra;
    }
    public void setLetra(String letra){
        this.letra = letra;
    }

    @Override
    public String toString(){
        return "[ " + this.idTema +
               " - " + this.track +
               " - " + this.nombre +
               " - " + this.duracion +
               " - " + this.compositor +
               " - " + letra;
    }
}
