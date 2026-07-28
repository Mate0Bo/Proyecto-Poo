/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

/**
 *
 * @author owners
 */
public class Estudiante extends Usuario {

    private String codigoEstudiante;
    private String carrera;

    public Estudiante() {
        super();
    }

    public Estudiante(String id, String nombre, String cedula, 
                     String codigoEstudiante, String carrera) {
        super(id, nombre, cedula);
        this.codigoEstudiante = codigoEstudiante;
        this.carrera = carrera;
    }

    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public void setCodigoEstudiante(String codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    @Override
    public String getTipoUsuario() {
        return "ESTUDIANTE";
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", cedula='" + getCedula() + '\'' +
                ", codigoEstudiante='" + codigoEstudiante + '\'' +
                ", carrera='" + carrera + '\'' +
                '}';
    }

    Object getCodigo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}