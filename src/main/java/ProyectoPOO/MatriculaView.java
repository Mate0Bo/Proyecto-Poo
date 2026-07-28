package ProyectoPOO;
import javax.swing.*;

public interface MatriculaView {
    JTextField getTxtMatId();
    
    JTextField getTxtMatCodigoEst(); 
    
    JTextField getTxtMatIdAsignatura();
    
    JButton getBtnMatricular();
    JTable getTblMatriculas();
}