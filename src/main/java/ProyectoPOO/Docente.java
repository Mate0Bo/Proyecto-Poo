/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

/**
 *
 * @author owners
 */
public class Docente extends Usuario {
    private String titulo;
    private String especialidad;

    public Docente() {
        super();
    }

    public Docente(String id, String nombre, String cedula, 
                  String titulo, String especialidad) {
        super(id, nombre, cedula);
        this.titulo = titulo;
        this.especialidad = especialidad;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String getTipoUsuario() {
        return "DOCENTE";
    }

    @Override
    public String toString() {
        return "Docente{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", cedula='" + getCedula() + '\'' +
                ", titulo='" + titulo + '\'' +
                ", especialidad='" + especialidad + '\'' +
                '}';
    }
}