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
public class AsignaturaDAO implements CRUD<Asignatura> {

    private MongoCollection<Document> coleccion;

    public AsignaturaDAO() {
        coleccion = ConexionMongoDB.getInstancia()
                .getDatabase()
                .getCollection("asignaturas");
    }

    @Override
    public void crear(Asignatura asignatura) throws Exception {
        Document doc = new Document("_id", asignatura.getId())
                .append("nombre", asignatura.getNombre())
                .append("creditos", asignatura.getCreditos())
                .append("idDocente", asignatura.getIdDocente());

        coleccion.insertOne(doc);
    }

    @Override
    public List<Asignatura> listar() {
        List<Asignatura> lista = new ArrayList<>();
        for (Document doc : coleccion.find()) {
            Asignatura a = new Asignatura(
                    doc.getString("_id"),
                    doc.getString("nombre"),
                    doc.getInteger("creditos", 0),
                    doc.getString("idDocente")
            );
            lista.add(a);
        }
        return lista;
    }

    @Override
    public void actualizar(Asignatura asignatura) throws Exception {
        Document doc = new Document("nombre", asignatura.getNombre())
                .append("creditos", asignatura.getCreditos())
                .append("idDocente", asignatura.getIdDocente());

        coleccion.updateOne(eq("_id", asignatura.getId()),
                new Document("$set", doc));
    }

    @Override
    public void eliminar(String id) throws Exception {
        coleccion.deleteOne(eq("_id", id));
    }

    @Override
    public Asignatura buscarPorId(String id) {
        Document doc = coleccion.find(eq("_id", id)).first();
        if (doc == null) {
            return null;
        }
        return new Asignatura(
                doc.getString("_id"),
                doc.getString("nombre"),
                doc.getInteger("creditos", 0),
                doc.getString("idDocente")
        );
    }
}