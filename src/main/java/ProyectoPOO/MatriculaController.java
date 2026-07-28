package ProyectoPOO;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.Date;
import java.util.List;

public class MatriculaController {
    private final MatriculaView vista;
    private final MatriculaDAO dao;

    public MatriculaController(MatriculaView vista) {
        this.vista = vista;
        this.dao = new MatriculaDAO();
        initEvents();
        cargarDatos();
    }

    MatriculaController(NewJFrame aThis, MatriculaDAO matriculaDAO) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private void initEvents() {
        vista.getBtnMatricular().addActionListener(e -> matricular());
    }

    private void matricular() {
        try {
            Matricula m = new Matricula(
                vista.getTxtMatId().getText(),
                vista.getTxtMatCodigoEst().getText(),
                vista.getTxtMatIdAsignatura().getText(),
                new Date() // Fecha actual automática
            );
            dao.crear(m);
            JOptionPane.showMessageDialog(null, "¡Estudiante Matriculado con Éxito!");
            
            // Limpiar campos (Opcional, pero recomendado)
            vista.getTxtMatId().setText("");
            vista.getTxtMatCodigoEst().setText("");
            vista.getTxtMatIdAsignatura().setText("");
            
            cargarDatos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    private void cargarDatos() {
        try {
            List<Matricula> lista = dao.listar();
            DefaultTableModel modelo = (DefaultTableModel) vista.getTblMatriculas().getModel();
            modelo.setRowCount(0);
            
            for (Matricula m : lista) {
                modelo.addRow(new Object[]{
                    m.getId(), 
                    m.getCodigoEstudiante(), // <--- CORREGIDO (Antes decía getEstudiante)
                    m.getIdAsignatura(),     // <--- CORREGIDO (Antes decía getAsignatura)
                    m.getFecha()
                });
            }
        } catch (Exception ex) {
             System.err.println("Error al cargar tabla: " + ex.getMessage());
        }
    }
}