/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
public class DocenteController {
private final DocenteView vista;
    private final DocenteDAO dao; // <--- Aquí usará tu DAO

    public DocenteController(DocenteView vista) {
        this.vista = vista;
        this.dao = new DocenteDAO(); // Instancia tu clase DAO
        inicializarEventos();
        cargarDatos();
    }

    private void inicializarEventos() {
        // Le damos vida a los botones
        vista.getBtnDocGuardar().addActionListener(e -> guardar());
        vista.getBtnDocActualizar().addActionListener(e -> actualizar());
        vista.getBtnDocEliminar().addActionListener(e -> eliminar());
        vista.getBtnDocLimpiar().addActionListener(e -> limpiarCampos());
        
        // Evento para cuando haces clic en la tabla (rellena los campos)
        vista.getTblDocentes().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                seleccionarFila();
            }
        });
    }

    private void guardar() {
        try {
            // Recogemos los datos de la vista
            Docente d = new Docente(
                vista.getTxtDocId().getText(),
                vista.getTxtDocNombre().getText(),
                vista.getTxtDocCedula().getText(),
                vista.getTxtDocTitulo().getText(),
                vista.getTxtDocEspecialidad().getText()
            );
            
            // Usamos tu DAO para guardar en MongoDB
            dao.crear(d);
            
            JOptionPane.showMessageDialog(null, "¡Docente guardado correctamente!");
            limpiarCampos();
            cargarDatos(); // Recargamos la tabla
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + ex.getMessage());
        }
    }

    private void actualizar() {
        try {
            Docente d = new Docente(
                vista.getTxtDocId().getText(),
                vista.getTxtDocNombre().getText(),
                vista.getTxtDocCedula().getText(),
                vista.getTxtDocTitulo().getText(),
                vista.getTxtDocEspecialidad().getText()
            );
            dao.actualizar(d);
            JOptionPane.showMessageDialog(null, "Docente actualizado.");
            limpiarCampos();
            cargarDatos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + ex.getMessage());
        }
    }

    private void eliminar() {
        try {
            String id = vista.getTxtDocId().getText();
            if(id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Seleccione un docente primero.");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION){
                dao.eliminar(id);
                JOptionPane.showMessageDialog(null, "Docente eliminado.");
                limpiarCampos();
                cargarDatos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
        }
    }

    private void cargarDatos() {
        try {
            List<Docente> lista = dao.listar();
            DefaultTableModel modelo = (DefaultTableModel) vista.getTblDocentes().getModel();
            modelo.setRowCount(0); // Limpia la tabla
            
            for (Docente d : lista) {
                // Agregamos cada docente a la tabla
                modelo.addRow(new Object[]{
                    d.getId(), 
                    d.getNombre(), 
                    d.getCedula(), 
                    d.getTitulo(), 
                    d.getEspecialidad()
                });
            }
        } catch (Exception ex) {
            System.err.println("Error cargando datos: " + ex.getMessage());
        }
    }

    private void seleccionarFila() {
        int fila = vista.getTblDocentes().getSelectedRow();
        if (fila >= 0) {
            // Pasamos los datos de la tabla a las cajas de texto
            vista.getTxtDocId().setText(vista.getTblDocentes().getValueAt(fila, 0).toString());
            vista.getTxtDocNombre().setText(vista.getTblDocentes().getValueAt(fila, 1).toString());
            vista.getTxtDocCedula().setText(vista.getTblDocentes().getValueAt(fila, 2).toString());
            vista.getTxtDocTitulo().setText(vista.getTblDocentes().getValueAt(fila, 3).toString());
            vista.getTxtDocEspecialidad().setText(vista.getTblDocentes().getValueAt(fila, 4).toString());
        }
    }

    private void limpiarCampos() {
        vista.getTxtDocId().setText("");
        vista.getTxtDocNombre().setText("");
        vista.getTxtDocCedula().setText("");
        vista.getTxtDocTitulo().setText("");
        vista.getTxtDocEspecialidad().setText("");
    }
}