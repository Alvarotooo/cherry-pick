package ejercicio2;

public class GestionApp {
    public void iniciar() {
        Usuario u1 = new Usuario("Alvaro", "Ruiz", "01/01/2007", "AlvaroInflu");
        Mensaje m1 = new Mensaje("Publicación SOLID", "12/02/2026", "Alvaro", "url");
        
        u1.publicarmensaje(m1);
        
        System.out.println("Usuario: " + u1.getNickName());
        for (Mensaje m : u1.getMensajes()) {
            System.out.println("- " + m.getTexto() + " [" + m.getEtiquetas() + "]");
        }
    }
}