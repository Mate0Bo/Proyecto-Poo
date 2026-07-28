package ProyectoPOO;
import javax.swing.*;

public interface AsignaturaView {
    JTextField getTxtAsigId();
    JTextField getTxtAsigNombre();
    JTextField getTxtAsigCreditos();
    
    // --- ESTA ES LA LÍNEA QUE TE FALTA ---
    JTextField getTxtAsigIdDocente(); 
    // -------------------------------------
    
    JButton getBtnAsigGuardar();
    JButton getBtnAsigActualizar();
    JButton getBtnAsigEliminar();
    JButton getBtnAsigLimpiar();
    
    JTable getTblAsignaturas();
}