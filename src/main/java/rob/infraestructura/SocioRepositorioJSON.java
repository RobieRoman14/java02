package rob.infraestructura;

import rob.dominio.Socio;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class SocioRepositorioJSON {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public SocioRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    public List<Socio> getAll() {
        List<Socio> lista = new ArrayList<>();

        try {
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(String.join("", contenido)).getAsJsonArray();

            for (JsonElement elemento : datos) {
                JsonObject fila = elemento.getAsJsonObject();

                String cedula = fila.get("cedula").getAsString();
                String nombre = fila.get("nombre").getAsString();
                String email = fila.get("email").getAsString();

                Socio socio = new Socio(cedula, nombre, email);
                lista.add(socio);
            }

            return lista;

        } catch (Exception e) {
            String mensaje = "Error al leer archivo JSON : " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
