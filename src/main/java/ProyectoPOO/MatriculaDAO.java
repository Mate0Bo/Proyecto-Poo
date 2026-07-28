package ProyectoPOO;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import org.bson.Document;
import java.util.ArrayList;
import java.util.List;
import static com.mongodb.client.model.Filters.eq;

public class MatriculaDAO implements CRUD<Matricula> {
    private final MongoCollection<Document> coleccion;

    public MatriculaDAO() {
        this.coleccion = ConexionMongoDB.getInstancia().getDatabase().getCollection("matriculas");
    }

    @Override
    public void crear(Matricula m) throws Exception {
        Document doc = new Document("_id", m.getId())
                .append("codigo_estudiante", m.getCodigoEstudiante()) 
                .append("id_asignatura", m.getIdAsignatura())
                .append("fecha", m.getFecha());
        coleccion.insertOne(doc);
    }

    @Override
    public List<Matricula> listar() throws Exception {
        List<Matricula> lista = new ArrayList<>();
        try (MongoCursor<Document> cursor = coleccion.find().iterator()) {
            while (cursor.hasNext()) {
                Document doc = cursor.next();
                Matricula m = new Matricula(
                    doc.getString("_id"),
                    doc.getString("codigo_estudiante"), 
                    doc.getString("id_asignatura"),
                    doc.getDate("fecha")
                );
                lista.add(m);
            }
        }
        return lista;
    }

    @Override public void actualizar(Matricula m) throws Exception { }
    @Override public void eliminar(String id) throws Exception { coleccion.deleteOne(eq("_id", id)); }
    @Override public Matricula buscarPorId(String id) throws Exception { return null; }
}