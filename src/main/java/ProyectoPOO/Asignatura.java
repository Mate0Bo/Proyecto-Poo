/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

/**
 *
 * @author owners
 */
public class Asignatura {

    private String id;
    private String nombre;
    private int creditos;
    private String idDocente; 

    public Asignatura() {
    }

    public Asignatura(String id, String nombre, int creditos, String idDocente) {
        this.id = id;
        this.nombre = nombre;
        this.creditos = creditos;
        this.idDocente = idDocente;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String getIdDocente() {
        return idDocente;
    }

    public void setIdDocente(String idDocente) {
        this.idDocente = idDocente;
    }

    @Override
    public String toString() {
        return nombre + " (" + creditos + " créditos)";
    }
}