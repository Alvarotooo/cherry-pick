package ejercicio2;

public class ControladorRedSocial {
    public void ejecutar() {
        // Seguimos usando nuestras ENTIDADES (E-R)
        Usuario u1 = new Usuario("Alvaro", "AlvaroInflu");
        u1.publicarmensaje(new Mensaje("¡Hola desde la GUI!", "12/02/2026", "Alvaro", "url"));
        u1.publicarmensaje(new Mensaje("SOLID es genial", "12/02/2026", "Alvaro", "url"));

        // Invocamos la ventana gráfica
        new VentanaRedSocial(u1);
    }
}