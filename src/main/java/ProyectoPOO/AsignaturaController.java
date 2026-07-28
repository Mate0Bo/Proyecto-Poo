    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AsignaturaController {

    private AsignaturaView vista;
    private AsignaturaDAO asignaturaDAO;
    private DocenteDAO docenteDAO;

    public AsignaturaController(AsignaturaView vista) throws Exception {
        this.vista = vista;
        this.asignaturaDAO = new AsignaturaDAO();
        this.docenteDAO = new DocenteDAO();

        cargarDatos();

        vista.getBtnAsigGuardar().addActionListener(e -> guardar());
        vista.getBtnAsigEliminar().addActionListener(e -> eliminar());
    }

    private void guardar() {
        try {
            Asignatura a = new Asignatura(
                    vista.getTxtAsigId().getText(),
                    vista.getTxtAsigNombre().getText(),
                    Integer.parseInt(vista.getTxtAsigCreditos().getText()),
                    vista.getTxtAsigIdDocente().getText()
            );
            asignaturaDAO.crear(a);
            cargarDatos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminar() {
        try {
            int fila = vista.getTblAsignaturas().getSelectedRow();
            if (fila >= 0) {
                String id = vista.getTblAsignaturas()
                        .getValueAt(fila, 0).toString();
                asignaturaDAO.eliminar(id);
                cargarDatos();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatos() throws Exception {
        List<Asignatura> lista = asignaturaDAO.listar();
        DefaultTableModel modelo =
                (DefaultTableModel) vista.getTblAsignaturas().getModel();
        modelo.setRowCount(0);

        for (Asignatura a : lista) {
            String nombreDocente = "No asignado";
            if (a.getIdDocente() != null && !a.getIdDocente().isEmpty()) {
                Docente d = docenteDAO.buscarPorId(a.getIdDocente());
                if (d != null) {
                    nombreDocente = d.getNombre();
                }
            }
            modelo.addRow(new Object[]{
                a.getId(),
                a.getNombre(),
                a.getCreditos(),
                nombreDocente
            });
        }
    }
}


