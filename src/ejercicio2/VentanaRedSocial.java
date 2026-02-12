package ejercicio2;

import javax.swing.*;
import java.awt.*;

public class VentanaRedSocial extends JFrame {
    public VentanaRedSocial(Usuario usuario) {
        super("Red Social - " + usuario.getNickName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new BorderLayout());

        DefaultListModel<String> modeloLista = new DefaultListModel<>();
        for (Mensaje m : usuario.getMensajes()) {
            modeloLista.addElement(m.getAutor() + ": " + m.getTexto());
        }

        JList<String> lista = new JList<>(modeloLista);
        add(new JLabel("Muro de mensajes:", SwingConstants.CENTER), BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
}