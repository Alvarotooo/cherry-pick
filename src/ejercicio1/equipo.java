package ejercicio1;

import java.util.ArrayList;

public class equipo {
    private String nombre;
    private ArrayList<jugador> jugadores;

    public equipo(String nombre) {
        this.nombre = nombre;
        this.jugadores = new ArrayList<>();
    }

    public void agregarJugador(String nick, String rango) {
        this.jugadores.add(new jugador(nick, rango));
    }

    public String getNombre() { return nombre; }
    public ArrayList<jugador> getJugadores() { return jugadores; }
}