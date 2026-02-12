package ejercicio1;

import java.util.ArrayList;

public class equipo {

	// Atributos privados
	private String nombre;
	private ArrayList<jugador> jugadores;

	// Constructor del equipo que inicializa la lista y define el nombre
	public equipo(String nombre) {
		this.nombre = nombre;
		jugadores = new ArrayList<jugador>();
	}

	// Este metodo agrega los jugadores a la lista insertando el nickname y el rango
	public void agregarjugadores(String nickname, String rango) {
		jugadores.add(new jugador(nickname, rango));
	}

	// Metodo para imprimir el nombre y los jugadores del equipo
	public void mostrarequipo() {
		System.out.println("El nombre del equipo es: " + nombre + " y los jugadores son: ");

		for (jugador jugador : jugadores) {
			System.out.println(jugador);
		}
	}

}
