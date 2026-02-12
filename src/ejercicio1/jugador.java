package ejercicio1;

public class jugador {

	// Creo los atributos y el constructor para usarlo posteriormente en la clase de
	// equipos
	private String nickname;
	private String rango;

	// Constructor
	public jugador(String nickname, String rango) {
		this.nickname = nickname;
		this.rango = rango;
	}

	// toString para poder imprimir los jugadores posteriormente
	@Override
	public String toString() {
		return "jugador: " + nickname + " rango: " + rango;
	}

}
