package ejercicio1;

public class test {

	public static void main(String[] args) {
		// Este primer ejercicio se trata de un caso de composición ya que un jugador no
		// puede existir sin un equipo.

		// Creo un equipo
		equipo e1 = new equipo("Compilers");

		// Le añado jugadores con el metodo de la clase equipo
		e1.agregarjugadores("dada", "Ascendente IV");
		e1.agregarjugadores("Alvarog", "Diamante V");
		e1.agregarjugadores("Alvaroplayer", "Carton V");
		e1.agregarjugadores("AlvaroGamer", "Plata V");

		// Lo imprimo
		System.out.println("El nombre del equipo es: " + e1.toString());

	}

}
