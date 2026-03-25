package controlador;

import modelo.Producto;
import modelo.ProductoDAO;
import vista.GestionProductos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorProductos {
    private GestionProductos vista;
    private ProductoDAO dao;

    public ControladorProductos(GestionProductos vista) {
        this.vista = vista;
        this.dao = new ProductoDAO();

        cargarTabla();

        vista.getBtnAgregar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarProducto();
            }
        });

        vista.getBtnModificar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modificarProducto();
            }
        });

        vista.getBtnEliminar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });

        vista.getTablaProductos().getSelectionModel().addListSelectionListener(_ -> {
            int fila = vista.getTablaProductos().getSelectedRow();
            if (fila >= 0) {
                DefaultTableModel modelo = (DefaultTableModel) vista.getTablaProductos().getModel();
                vista.getTablaProductos().setRowSelectionInterval(fila, fila);
                vista.getTablaProductos().setColumnSelectionInterval(0, 4);

                vista.getTablaProductos().scrollRectToVisible(vista.getTablaProductos().getCellRect(fila, 0, true));
                vista.getTablaProductos().setColumnSelectionAllowed(false);
            }
        });
    }

    private void cargarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) vista.getTablaProductos().getModel();
        modelo.setRowCount(0);
        for (Producto p : dao.listarProductos()) {
            modelo.addRow(new Object[]{
                p.getId(), p.getNombre(), p.getDescripcion(), p.getCantidad(), p.getPrecio()
            });
        }
    }

    private void agregarProducto() {
        try {
            String nombre = vista.getTablaProductos().getToolTipText();
            String descripcion = vista.getTablaProductos().getToolTipText();
            int cantidad = Integer.parseInt(vista.getTablaProductos().getToolTipText());
            double precio = Double.parseDouble(vista.getTablaProductos().getToolTipText());

            Producto p = new Producto(nombre, descripcion, cantidad, precio);
            if (dao.agregarProducto(p)) {
                cargarTabla();
                JOptionPane.showMessageDialog(vista, "Producto agregado correctamente");
            } else {
                JOptionPane.showMessageDialog(vista, "Error al agregar producto");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Datos inválidos");
        }
    }

    private void modificarProducto() {
        int fila = vista.getTablaProductos().getSelectedRow();
        if (fila >= 0) {
            int id = (int) vista.getTablaProductos().getValueAt(fila, 0);
            try {
                String nombre = vista.getTablaProductos().getToolTipText();
                String descripcion = vista.getTablaProductos().getToolTipText();
                int cantidad = Integer.parseInt(vista.getTablaProductos().getToolTipText());
                double precio = Double.parseDouble(vista.getTablaProductos().getToolTipText());

                Producto p = new Producto(id, nombre, descripcion, cantidad, precio);
                if (dao.modificarProducto(p)) {
                    cargarTabla();
                    JOptionPane.showMessageDialog(vista, "Producto modificado correctamente");
                } else {
                    JOptionPane.showMessageDialog(vista, "Error al modificar producto");
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(vista, "Datos inválidos");
            }
        } else {
            JOptionPane.showMessageDialog(vista, "Selecciona un producto para modificar");
        }
    }

    private void eliminarProducto() {
        int fila = vista.getTablaProductos().getSelectedRow();
        if (fila >= 0) {
            int id = (int) vista.getTablaProductos().getValueAt(fila, 0);
            int confirm = JOptionPane.showConfirmDialog(vista, "¿Seguro que deseas eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.eliminarProducto(id)) {
                    cargarTabla();
                    JOptionPane.showMessageDialog(vista, "Producto eliminado");
                } else {
                    JOptionPane.showMessageDialog(vista, "Error al eliminar producto");
                }
            }
        } else {
            JOptionPane.showMessageDialog(vista, "Selecciona un producto para eliminar");
        }
    }
}

