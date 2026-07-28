/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoPOO;
import java.util.List;
/**
 *
 * @author owners
 */
public interface CRUD <T> {
    void crear(T objeto) throws Exception;
    List<T> listar() throws Exception;
    void actualizar(T objeto) throws Exception;
    void eliminar(String id) throws Exception;
    T buscarPorId(String id) throws Exception;
}