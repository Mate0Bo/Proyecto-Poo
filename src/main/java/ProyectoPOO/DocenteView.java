/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoPOO;
import javax.swing.*;
/**
 *
 * @author owners
 */
public interface DocenteView {
   JTextField getTxtDocId();
    JTextField getTxtDocNombre();
    JTextField getTxtDocCedula();
    JTextField getTxtDocTitulo();
    JTextField getTxtDocEspecialidad();
    
    // Métodos para obtener los botones
    JButton getBtnDocGuardar();
    JButton getBtnDocActualizar();
    JButton getBtnDocEliminar();
    JButton getBtnDocLimpiar();
    
    // Método para la tabla
    JTable getTblDocentes();
}