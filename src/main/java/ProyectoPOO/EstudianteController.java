/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

/**
 *
 * @author owners
 */
public class EstudianteController {
  
    private final EstudianteView vista;
    private final EstudianteDAO dao;

    public EstudianteController(EstudianteView vista) {
        this.vista = vista;
        this.dao = new EstudianteDAO(); // Java lo encuentra automáticamente
        inicializarEventos();
        cargarDatos();
    }

    EstudianteController(NewJFrame vista, EstudianteDAO estudianteDAO) {
        this.vista = vista;
        this.dao = estudianteDAO;
    }

    private void inicializarEventos() {
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnActualizar().addActionListener(e -> actualizar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> limpiarCampos());
        
        // Evento para seleccionar fila de la tabla
        vista.getTabla().addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                seleccionarFila();
            }
        });
    }

    private void guardar() {
        try {
            // Validar campos (Java encuentra la clase Validador automáticamente)
            Validador.validarCampoNoVacio(vista.getTxtId().getText(), "ID");
            Validador.validarCampoNoVacio(vista.getTxtNombre().getText(), "Nombre");
            Validador.validarCedula(vista.getTxtCedula().getText());
            Validador.validarCampoNoVacio(vista.getTxtCodigo().getText(), "Código");
            Validador.validarCampoNoVacio(vista.getTxtCarrera().getText(), "Carrera");

            // Crear estudiante
            Estudiante estudiante = new Estudiante(
                    vista.getTxtId().getText(),
                    vista.getTxtNombre().getText(),
                    vista.getTxtCedula().getText(),
                    vista.getTxtCodigo().getText(),
                    vista.getTxtCarrera().getText()
            );

            dao.crear(estudiante);
            JOptionPane.showMessageDialog(null, "Estudiante guardado correctamente");
            limpiarCampos();
            cargarDatos();
        } catch (ValidacionException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), 
                    "Error de Validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + ex.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizar() {
        try {
            String id = vista.getTxtId().getText();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Seleccione un estudiante de la tabla");
                return;
            }

            Estudiante estudiante = new Estudiante(
                    id,
                    vista.getTxtNombre().getText(),
                    vista.getTxtCedula().getText(),
                    vista.getTxtCodigo().getText(),
                    vista.getTxtCarrera().getText()
            );

            dao.actualizar(estudiante);
            JOptionPane.showMessageDialog(null, "Estudiante actualizado correctamente");
            limpiarCampos();
            cargarDatos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + ex.getMessage());
        }
    }

    private void eliminar() {
        try {
            String id = vista.getTxtId().getText();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Seleccione un estudiante de la tabla");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(null, 
                    "¿Está seguro de eliminar este estudiante?", 
                    "Confirmar", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                dao.eliminar(id);
                JOptionPane.showMessageDialog(null, "Estudiante eliminado correctamente");
                limpiarCampos();
                cargarDatos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + ex.getMessage());
        }
    }

    private void cargarDatos() {
        try {
            List<Estudiante> estudiantes = dao.listar();
            DefaultTableModel modelo = (DefaultTableModel) vista.getTabla().getModel();
            modelo.setRowCount(0);
            
            for (Estudiante est : estudiantes) {
                Object[] fila = {
                    est.getId(),
                    est.getNombre(),
                    est.getCedula(),
                    est.getCodigoEstudiante(),
                    est.getCarrera()
                };
                modelo.addRow(fila);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al cargar datos: " + ex.getMessage());
        }
    }

    private void seleccionarFila() {
        int fila = vista.getTabla().getSelectedRow();
        if (fila >= 0) {
            vista.getTxtId().setText(vista.getTabla().getValueAt(fila, 0).toString());
            vista.getTxtNombre().setText(vista.getTabla().getValueAt(fila, 1).toString());
            vista.getTxtCedula().setText(vista.getTabla().getValueAt(fila, 2).toString());
            vista.getTxtCodigo().setText(vista.getTabla().getValueAt(fila, 3).toString());
            vista.getTxtCarrera().setText(vista.getTabla().getValueAt(fila, 4).toString());
        }
    }

    private void limpiarCampos() {
        vista.getTxtId().setText("");
        vista.getTxtNombre().setText("");
        vista.getTxtCedula().setText("");
        vista.getTxtCodigo().setText("");
        vista.getTxtCarrera().setText("");
    }
}