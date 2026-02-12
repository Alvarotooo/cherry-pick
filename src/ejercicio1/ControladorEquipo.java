package ejercicio1;

public class ControladorEquipo {
    public void ejecutar() {
        equipo e1 = new equipo("Compilers");
        e1.agregarJugador("dada", "Ascendente IV");
        e1.agregarJugador("Alvarog", "Diamante V");

        System.out.println("--- ENTIDAD EQUIPO: " + e1.getNombre() + " ---");
        for (jugador j : e1.getJugadores()) {
            System.out.println(j);
        }
    }
}