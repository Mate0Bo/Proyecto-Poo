/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoPOO;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;

import org.bson.Document;

import java.util.ArrayList;
import java.util.List;
import  static com.mongodb.client.model.Filters.eq;
public class EstudianteDAO implements CRUD<Estudiante>{
    private final MongoCollection<Document> coleccion;

    public EstudianteDAO() {
        this.coleccion = ConexionMongoDB.getInstancia()
                .getDatabase()
                .getCollection("estudiantes");
    }

    @Override
    public void crear(Estudiante estudiante) throws Exception {
        try {
            Document doc = new Document("_id", estudiante.getId())
                    .append("nombre", estudiante.getNombre())
                    .append("cedula", estudiante.getCedula())
                    .append("codigoEstudiante", estudiante.getCodigoEstudiante())
                    .append("carrera", estudiante.getCarrera());
            coleccion.insertOne(doc);
        } catch (Exception e) {
            throw new Exception("Error al crear estudiante: " + e.getMessage());
        }
    }

    @Override
    public List<Estudiante> listar() throws Exception {
    List<Estudiante> estudiantes = new ArrayList<>();
    try (MongoCursor<Document> cursor = coleccion.find().iterator()) {
        while (cursor.hasNext()) {
            Document doc = cursor.next();
            
            // Usamos String.valueOf(doc.get("_id")) para convertir ObjectId o String a texto sin error
            String id = doc.get("_id") != null ? doc.get("_id").toString() : "";

            Estudiante est = new Estudiante(
                    id,
                    doc.getString("nombre"),
                    doc.getString("cedula"),
                    doc.getString("codigoEstudiante"),
                    doc.getString("carrera")
            );
            estudiantes.add(est);
        }
    } catch (Exception e) {
        throw new Exception("Error al listar estudiantes: " + e.getMessage());
    }
    return estudiantes;
}

    @Override
    public void actualizar(Estudiante estudiante) throws Exception {
        try {
            Document doc = new Document("nombre", estudiante.getNombre())
                    .append("cedula", estudiante.getCedula())
                    .append("codigoEstudiante", estudiante.getCodigoEstudiante())
                    .append("carrera", estudiante.getCarrera());
            coleccion.updateOne(eq("_id", estudiante.getId()), 
                              new Document("$set", doc));
        } catch (Exception e) {
            throw new Exception("Error al actualizar estudiante: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) throws Exception {
        try {
            coleccion.deleteOne(eq("_id", id));
        } catch (Exception e) {
            throw new Exception("Error al eliminar estudiante: " + e.getMessage());
        }
    }

    @Override
    public Estudiante buscarPorId(String id) throws Exception {
    try {
        Document doc = coleccion.find(eq("_id", id)).first();
        if (doc != null) {
            String idStr = doc.get("_id") != null ? doc.get("_id").toString() : "";
            return new Estudiante(
                    idStr,
                    doc.getString("nombre"),
                    doc.getString("cedula"),
                    doc.getString("codigoEstudiante"),
                    doc.getString("carrera")
            );
        }
    } catch (Exception e) {
        throw new Exception("Error al buscar estudiante: " + e.getMessage());
    }
    return null;
}
}