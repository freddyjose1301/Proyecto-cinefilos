import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VistaMenuPrincipal extends JFrame {
    public JButton btnAgregarProductos;

    public VistaMenuPrincipal() {
        setTitle("Menú Principal");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        btnAgregarProductos = new JButton("Agregar productos");
        add(btnAgregarProductos);
    }
}


