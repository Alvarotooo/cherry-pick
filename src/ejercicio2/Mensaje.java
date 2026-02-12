package ejercicio2;

import java.util.ArrayList;

public class Mensaje {
    private String texto;
    private String fechaPublicacion;
    private String autor;
    private ArrayList<String> etiquetas;
    private String imagen;

    public Mensaje(String texto, String fecha, String autor, String imagen) {
        this.texto = texto;
        this.fechaPublicacion = fecha;
        this.autor = autor;
        this.imagen = imagen;
        this.etiquetas = new ArrayList<>();
    }

    public void agregaretiqueta(String eti) { etiquetas.add(eti); }
    public String getTexto() { return texto; }
    public String getAutor() { return autor; }
    public ArrayList<String> getEtiquetas() { return etiquetas; }
}