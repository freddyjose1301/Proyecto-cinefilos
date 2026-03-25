import modelo.Usuario;
import vista.InicioSesion;
import controlador.ControladorLogin;

public class main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            InicioSesion vista = new InicioSesion();
            Usuario modelo = new Usuario();
            new ControladorLogin(vista, modelo);
            vista.setVisible(true);
        });
    }
}

