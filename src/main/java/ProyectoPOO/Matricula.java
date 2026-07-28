/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;
import java.util.Date;
/**
 *
 * @author owners
 */
public class Matricula {
 private String id;
    private String codigoEstudiante; // El estudiante que se matricula
    private String idAsignatura;     // La materia que va a tomar
    private Date fecha;              // La fecha de hoy

    public Matricula() {
    }

    public Matricula(String id, String codigoEstudiante, String idAsignatura, Date fecha) {
        this.id = id;
        this.codigoEstudiante = codigoEstudiante;
        this.idAsignatura = idAsignatura;
        this.fecha = fecha;
    }

   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getCodigoEstudiante() { return codigoEstudiante; }
    public void setCodigoEstudiante(String codigoEstudiante) { this.codigoEstudiante = codigoEstudiante; }
    
    public String getIdAsignatura() { return idAsignatura; }
    public void setIdAsignatura(String idAsignatura) { this.idAsignatura = idAsignatura; }
    
    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }
}   

