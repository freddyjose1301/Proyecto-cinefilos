package controlador;

import vista.VistaMenuPrincipal;
import vista.GestionProductos;

public class ControladorMenuPrincipal {
    private VistaMenuPrincipal vistaMenu;

    public ControladorMenuPrincipal(VistaMenuPrincipal vistaMenu) {
        this.vistaMenu = vistaMenu;

        // Acción para botón "Agregar Productos"
        this.vistaMenu.getBtnAgregarProductos().addActionListener(_ -> {
            abrirGestionProductos();
        });

        // Puedes agregar más acciones para otros botones aquí
    }

    private void abrirGestionProductos() {
        GestionProductos vistaProductos = new GestionProductos();
        ControladorProductosAdmin controladorProductos = new ControladorProductosAdmin(vistaProductos);
        vistaProductos.setVisible(true);
    }
}

