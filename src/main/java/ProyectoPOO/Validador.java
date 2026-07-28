/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author owners
 */
public class Validador {

    /**
     * Valida que un campo no esté vacío
     */
    public static void validarCampoNoVacio(String campo, String nombreCampo) 
            throws ValidacionException {
        if (campo == null || campo.trim().isEmpty()) {
            throw new ValidacionException("El campo " + nombreCampo + " no puede estar vacío");
        }
    }

    /**
     * Valida formato de cédula ecuatoriana (10 dígitos)
     */
    public static void validarCedula(String cedula) throws ValidacionException {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            throw new ValidacionException("La cédula debe contener exactamente 10 dígitos");
        }
    }

    /**
     * Valida que un número sea positivo
     */
    public static void validarNumeroPositivo(int numero, String nombreCampo) 
            throws ValidacionException {
        if (numero <= 0) {
            throw new ValidacionException("El campo " + nombreCampo + " debe ser mayor a 0");
        }
    }

    /**
     * Valida formato de email
     */
    public static void validarEmail(String email) throws ValidacionException {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        if (email == null || !email.matches(regex)) {
            throw new ValidacionException("El formato del email no es válido");
        }
    }
}