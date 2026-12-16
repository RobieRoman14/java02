
package rob.infraestructura;

import rob.dominio.Entrenador;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class EntrenadorRepositorioJSON {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public EntrenadorRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    public List<Entrenador> getAll() {
        List<Entrenador> lista = new ArrayList<>();

        try {
            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido)
                    .getAsJsonArray();

            for (int i = 0; i < datos.size(); i++) {

                JsonObject objeto = datos.get(i).getAsJsonObject();

                String idEntrenador = objeto.get("idEntrenador").getAsString();
                String nombre = objeto.get("nombre").getAsString();
                String especialidad = objeto.get("especialidad").getAsString();
                String telefono = objeto.get("telefono").getAsString();
                String correo = objeto.get("correo").getAsString();
                String precio = objeto.get("precio").getAsString();
                String fechaDisponible = objeto.get("fechaDisponible").getAsString();

                Entrenador entrenador = new Entrenador(
                    idEntrenador,
                    nombre,
                    especialidad,
                    telefono,
                    correo,
                    precio,
                    fechaDisponible
                );

                lista.add(entrenador);
            }

            return lista;

        } catch (Exception e) {
            String mensaje = "Error al leer archivo JSON : " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
