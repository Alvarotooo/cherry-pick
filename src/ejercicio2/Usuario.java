package ejercicio2;

import java.util.ArrayList;

public class Usuario {
    private String nombre;
    private String nickName;
    private ArrayList<Mensaje> mensajes;

    public Usuario(String nombre, String nickName) {
        this.nombre = nombre;
        this.nickName = nickName;
        this.mensajes = new ArrayList<>();
    }

    public void publicarmensaje(Mensaje m) { mensajes.add(m); }
    public String getNickName() { return nickName; }
    public ArrayList<Mensaje> getMensajes() { return mensajes; }
}