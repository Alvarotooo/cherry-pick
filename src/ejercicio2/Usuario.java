package ejercicio2;

import java.util.ArrayList;

public class Usuario {

	// Atributos
	private String nombre;
	private String apellidos;
	private String fechaNacimiento;
	private String nickName;
	private ArrayList<Mensaje> mensajes;

	// Constructor
	public Usuario(String nombre, String apellidos, String fechaNacimiento, String nickName) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fechaNacimiento = fechaNacimiento;
		this.nickName = nickName;
		this.mensajes = new ArrayList<Mensaje>();
	}

	// Metodos que publican y eliminan los mensajes
	public void publicarmensaje(Mensaje txt) {
		mensajes.add(txt);
	}

	public void eliminarmensaje(Mensaje txt) {
		mensajes.remove(txt);
	}

	// Metodo que imprime los datos del usuario asi como sus mensajes
	public void mostrarusuario() {
		System.out.println("El usuario es " + nombre + " " + apellidos + " nació el " + fechaNacimiento + " nickName: "
				+ nickName + " sus mensajes: ");

		// Para poder mostrar todos los mensajes de los usuarios he tenido que crear
		// este foreach que llame al metodo de mostrarmensaje() porque sino se imprime
		// lo que yo creo que es la dirección de memoria
		for (Mensaje mensaje : mensajes) {
			mensaje.mostrarmensaje();
		}
	}
}
