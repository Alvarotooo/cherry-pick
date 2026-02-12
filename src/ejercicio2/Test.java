package ejercicio2;

public class Test {

	public static void main(String[] args) {
		// Es agregación porque el mensaje puede existir sin tener que depender del
		// usuario

		// Creo dos usuario y dos mensajes
		Usuario u1 = new Usuario("Alvaro", "Ruiz", "01/01/2007", "AlvaroInflu");
		Usuario u2 = new Usuario("Lucas", "Jardinero", "08/04/1999", "LucasCocina");

		Mensaje m1 = new Mensaje("Publicación root", "12/02/2026", "Paquito", "https://paquitonavarro");
		Mensaje m2 = new Mensaje("En la playita", "17/06/2023", "Sandra", "https://SandraDisfrutona");

		// Publico dos mensajes, uno para cada usuario
		u1.publicarmensaje(m1);
		u2.publicarmensaje(m2);

		// Para cambiar la imagen del texto uso el setter de imagen
		m1.setImagen("https://programacion");

		// Agrego una etiqueta con el metodo creado previamente
		m2.agregaretiqueta("#Veraneo");

		// Muestro los dos usuarios con sus mensajes
		u1.mostrarusuario();
		System.out.println("");
		u2.mostrarusuario();
	}

}
