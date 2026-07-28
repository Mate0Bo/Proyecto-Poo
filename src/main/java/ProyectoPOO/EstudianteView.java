/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoPOO;

import javax.swing.*;


public interface EstudianteView {
    JTextField getTxtId();
    JTextField getTxtNombre();
    JTextField getTxtCedula();
    JTextField getTxtCodigo();
    JTextField getTxtCarrera();
    JButton getBtnGuardar();
    JButton getBtnActualizar();
    JButton getBtnEliminar();
    JButton getBtnLimpiar();
    JTable getTabla();
}