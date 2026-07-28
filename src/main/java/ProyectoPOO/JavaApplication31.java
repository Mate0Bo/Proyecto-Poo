/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ProyectoPOO;
import javax.swing.UIManager;
/**
 *
 * @author owners
 */
public class JavaApplication31 {

    public static void main(String[] args) {
       try {
            ConexionMongoDB.getInstancia();
            System.out.println("Sistema de Gestión Académica iniciado correctamente");
        } catch (Exception e) {
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
            return;
        }

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        java.awt.EventQueue.invokeLater(() -> {
            NewJFrame frame = new NewJFrame();
            frame.setVisible(true);
        });
    }
}