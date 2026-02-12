package ejercicio1;

public class EjecutorEjercicio1 {
    public void ejecutar() {
        equipo e1 = new equipo("Compilers");
        e1.agregarjugadores("dada", "Ascendente IV");
        e1.agregarjugadores("Alvarog", "Diamante V");
        
        System.out.println("Equipo: " + e1.getNombre());
        for (jugador j : e1.getJugadores()) {
            System.out.println(j);
        }
    }
}