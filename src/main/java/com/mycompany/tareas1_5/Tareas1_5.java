package com.mycompany.tareas1_5;
import javax.swing.SwingUtilities;

public class Tareas1_5 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaProductos ventana = new VentanaProductos();
            ventana.setVisible(true);
        });
    }
}
