package vista;

import javax.swing.*;

public class GestionProductos extends JFrame {
    public GestionProductos() {
        setTitle("Gestión de Productos");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Aquí va la gestión de productos", SwingConstants.CENTER);
        add(label);
    }
}



