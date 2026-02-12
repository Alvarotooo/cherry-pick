package ejercicio2;

public class ControladorRedSocial {
    public void ejecutar() {
        Usuario u1 = new Usuario("Alvaro", "AlvaroInflu");
        Mensaje m1 = new Mensaje("Publicación SOLID", "12/02/2026", "Alvaro", "url");
        m1.agregaretiqueta("#Java");
        
        u1.publicarmensaje(m1);

        System.out.println("--- ENTIDAD USUARIO: " + u1.getNickName() + " ---");
        for (Mensaje m : u1.getMensajes()) {
            System.out.println("Mensaje: " + m.getTexto() + " | Etiquetas: " + m.getEtiquetas());
        }
    }
}