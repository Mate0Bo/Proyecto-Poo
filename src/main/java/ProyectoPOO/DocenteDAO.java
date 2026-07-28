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

import static com.mongodb.client.model.Filters.eq;
/**
 *
 * @author owners
 */
public class DocenteDAO  implements CRUD<Docente> {
    private final MongoCollection<Document> coleccion;

    public DocenteDAO() {
        this.coleccion = ConexionMongoDB.getInstancia()
                .getDatabase()
                .getCollection("docentes");
    }
    @Override
    public void crear(Docente docente) throws Exception {
        try {
            Document doc = new Document("_id", docente.getId())
                    .append("nombre", docente.getNombre())
                    .append("cedula", docente.getCedula())
                    .append("titulo", docente.getTitulo())
                    .append("especialidad", docente.getEspecialidad());
            coleccion.insertOne(doc);
        } catch (Exception e) {
            throw new Exception("Error al crear docente: " + e.getMessage());
        }
    }

    @Override
    public List<Docente> listar() throws Exception {
    List<Docente> docentes = new ArrayList<>();
    try (MongoCursor<Document> cursor = coleccion.find().iterator()) {
        while (cursor.hasNext()) {
            Document doc = cursor.next();
            
            // Convierte el _id (ObjectId) a String de forma segura
            String id = doc.get("_id") != null ? doc.get("_id").toString() : "";

            Docente docent = new Docente(
                    id,
                    doc.getString("nombre"),
                    doc.getString("cedula"),
                    doc.getString("titulo"),
                    doc.getString("especialidad")
            );
            docentes.add(docent);
        }
    } catch (Exception e) {
        throw new Exception("Error al listar docentes: " + e.getMessage());
    }
    return docentes;
}

    @Override
    public void actualizar(Docente docente) throws Exception {
        try {
            Document doc = new Document("nombre", docente.getNombre())
                    .append("cedula", docente.getCedula())
                    .append("titulo", docente.getTitulo())
                    .append("especialidad", docente.getEspecialidad());
            coleccion.updateOne(eq("_id", docente.getId()), 
                              new Document("$set", doc));
        } catch (Exception e) {
            throw new Exception("Error al actualizar docente: " + e.getMessage());
        }
    }

    @Override
    public void eliminar(String id) throws Exception {
        try {
            coleccion.deleteOne(eq("_id", id));
        } catch (Exception e) {
            throw new Exception("Error al eliminar docente: " + e.getMessage());
        }
    }

    @Override
    public Docente buscarPorId(String id) throws Exception {
    try {
        Document doc = coleccion.find(eq("_id", id)).first();
        if (doc != null) {
            String idStr = doc.get("_id") != null ? doc.get("_id").toString() : "";
            return new Docente(
                    idStr,
                    doc.getString("nombre"),
                    doc.getString("cedula"),
                    doc.getString("titulo"),
                    doc.getString("especialidad")
            );
        }
    } catch (Exception e) {
        throw new Exception("Error al buscar docente: " + e.getMessage());
    }
    return null;
}
}