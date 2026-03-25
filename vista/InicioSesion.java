package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.InputStream;

public class InicioSesion extends JFrame {
    private JTextField usuarioField;
    private JPasswordField claveField;
    private JButton ingresarBtn;
    private Font fuenteCine;

    public InicioSesion() {
        cargarFuente();

        // Ventana de inicio de sesión Adiministrador
        setTitle("Inicio de Sesion");
        setSize(400, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setContentPane(new FondoPanel());
        setLayout(null);

        // Panel redondeado al centro
        RoundedPanel panelCentro = new RoundedPanel(new Color(0, 0, 0, 130), 30);
        panelCentro.setLayout(null);
        panelCentro.setBounds(20, 130, 340, 300);
        add(panelCentro);

        // Título
        JLabel tituloLbl = new JLabel("Inicie sesión");
        tituloLbl.setBounds(30, 30, 280, 40);
        tituloLbl.setForeground(Color.decode("#fff5cd"));
        if (fuenteCine != null) {
            tituloLbl.setFont(fuenteCine.deriveFont(36f));
        } else {
            tituloLbl.setFont(new Font("SansSerif", Font.BOLD, 24));
        }
        panelCentro.add(tituloLbl);

        // Etiquetas y campos de texto
        JLabel usuarioLbl = new JLabel("Usuario:");
        usuarioLbl.setBounds(30, 90, 80, 25);
        usuarioLbl.setForeground(Color.WHITE);
        panelCentro.add(usuarioLbl);

        usuarioField = new JTextField();
        usuarioField.setBounds(120, 90, 180, 25);
        panelCentro.add(usuarioField);

        JLabel claveLbl = new JLabel("Contraseña:");
        claveLbl.setBounds(30, 130, 100, 25);
        claveLbl.setForeground(Color.WHITE);
        panelCentro.add(claveLbl);

        claveField = new JPasswordField();
        claveField.setBounds(120, 130, 180, 25);
        panelCentro.add(claveField);

        // Botones
        ingresarBtn = crearBotonConEstilo("Ingresar", Color.decode("#00237c"), Color.decode("#fff5cd"));
        ingresarBtn.setBounds(30, 180, 270, 40);
        if (fuenteCine != null) ingresarBtn.setFont(fuenteCine.deriveFont(17f));
        panelCentro.add(ingresarBtn);
    }

    // Cargar fuente personalizada
    private void cargarFuente() {
        try {
            InputStream is = getClass().getResourceAsStream("/recursos/Coolvetica Rg.otf");
            fuenteCine = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (Exception e) {
            System.err.println("No se pudo cargar la fuente personalizada.");
            fuenteCine = null;
        }
    }

    // Estilo para botones
    private JButton crearBotonConEstilo(String texto, Color fondo, Color textoColor) {
        JButton boton = new JButton(texto);
        boton.setFocusPainted(false);
        boton.setBackground(fondo);
        boton.setForeground(textoColor);
        boton.setBorder(BorderFactory.createLineBorder(textoColor, 2, true));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover
        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(fondo.darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                boton.setBackground(fondo);
            }
        });

        return boton;
    }

    // Panel personalizado con fondo
    class FondoPanel extends JPanel {
        private Image fondo;

        public FondoPanel() {
            try {
                fondo = new ImageIcon(getClass().getResource("/recursos/Diseño sin título (16).png")).getImage();
            } catch (Exception e) {
                System.err.println("No se pudo cargar la imagen de fondo.");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (fondo != null) {
                g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // Clase panel redondeado
    class RoundedPanel extends JPanel {
        private Color backgroundColor;
        private int cornerRadius;

        public RoundedPanel(Color bgColor, int radius) {
            backgroundColor = bgColor;
            cornerRadius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Dimension arcs = new Dimension(cornerRadius, cornerRadius);
            Graphics2D graphics = (Graphics2D) g;
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setColor(backgroundColor);
            graphics.fillRoundRect(0, 0, getWidth(), getHeight(), arcs.width, arcs.height);
        }
    }

    // Listeners y métodos para el controlador
    public void agregarListenerIngresar(ActionListener listener) {
        ingresarBtn.addActionListener(listener);
    }

    public String getUsuario() {
        return usuarioField.getText();
    }

    public String getClave() {
        return new String(claveField.getPassword());
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void cerrar() {
        setVisible(false);
        dispose();
    }
}