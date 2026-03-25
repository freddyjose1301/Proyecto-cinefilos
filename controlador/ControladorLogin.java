package controlador;

import modelo.Usuario;
import vista.InicioSesion;
import vista.VistaMenuPrincipal;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorLogin {
    private InicioSesion vistaLogin;
    private Usuario modeloUsuario;

    public ControladorLogin(InicioSesion vistaLogin, Usuario modeloUsuario) {
        this.vistaLogin = vistaLogin;
        this.modeloUsuario = modeloUsuario;

        this.vistaLogin.agregarListenerIngresar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String usuario = vistaLogin.getUsuario();
                String clave = vistaLogin.getClave();

                if (modeloUsuario.validar(usuario, clave)) {
                    vistaLogin.cerrar();
                    VistaMenuPrincipal menu = new VistaMenuPrincipal();
                    menu.setVisible(true);
                } else {
                    vistaLogin.mostrarMensaje("Usuario o contraseña incorrectos.");
                }
            }
        });
    }
}
