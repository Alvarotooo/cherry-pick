package ejercicio1;

public class jugador {
    private String nickname;
    private String rango;

    public jugador(String nickname, String rango) {
        this.nickname = nickname;
        this.rango = rango;
    }

    public String getNickname() { return nickname; }
    public String getRango() { return rango; }

    @Override
    public String toString() {
        return "Jugador: " + nickname + " | Rango: " + rango;
    }
}