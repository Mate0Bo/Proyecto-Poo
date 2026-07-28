/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

/**
 *
 * @author owners
 */
public class ValidacionException extends Exception {
    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}

/**
 * Excepción para errores de base de datos
 */
class DatabaseException extends Exception {
    public DatabaseException(String mensaje) {
        super(mensaje);
    }
    
    public DatabaseException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

/**
 * Excepción para registro duplicado
 */
class RegistroDuplicadoException extends Exception {
    public RegistroDuplicadoException(String mensaje) {
        super(mensaje);
    }
}