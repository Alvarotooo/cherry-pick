package ejercicio2;

import java.util.ArrayList;

public class Mensaje {

	// Atributos
	private String texto;
	private String fechaPublicacion;
	private String autor;
	private ArrayList<String> etiquetas;
	private String imagen;

	// Constructor en donde entre otras cosas inicializo los atributos
	public Mensaje(String texto, String fechaPublicacion, String autor, String imagen) {
		this.texto = texto;
		this.fechaPublicacion = fechaPublicacion;
		this.autor = autor;
		this.etiquetas = new ArrayList<String>();
		this.imagen = imagen;
	}

	// Metodos para añadir y eliminar etiquetas
	public void agregaretiqueta(String eti) {
		etiquetas.add(eti);
	}

	public void eliminaretiqueta(String eti) {
		etiquetas.remove(eti);
	}

	// Setter por si luego queremos cambiar la imagen
	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	// Metodo que usaremos despues para imprimir el mensaje
	public void mostrarmensaje() {
		System.out.println("Mensaje: " + texto + " fecha publicación: " + fechaPublicacion + " Autor: " + autor
				+ " etiquetas: " + etiquetas + " url de la imagen: " + imagen);
	}
}
