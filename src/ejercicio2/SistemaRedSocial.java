package ejercicio2;

public class SistemaRedSocial {
    public void ejecutar() {
        // Movimos toda la lógica del antiguo main aquí
        Usuario u1 = new Usuario("Alvaro", "Ruiz", "01/01/2007", "AlvaroInflu");
        Usuario u2 = new Usuario("Lucas", "Jardinero", "08/04/1999", "LucasCocina");

        Mensaje m1 = new Mensaje("Publicación root", "12/02/2026", "Paquito", "https://paquitonavarro");
        Mensaje m2 = new Mensaje("En la playita", "17/06/2023", "Sandra", "https://SandraDisfrutona");

        u1.publicarmensaje(m1);
        u2.publicarmensaje(m2);

        m1.setImagen("https://programacion");
        m2.agregaretiqueta("#Veraneo");

        u1.mostrarusuario();
        System.out.println("");
        u2.mostrarusuario();
    }
}