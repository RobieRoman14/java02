package rob.infraestructura;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import rob.dominio.Entrenador;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EntrenadorRepositorioJSON implements EntrenadorRepositorio {

    // Atributos
    private final String nombreArchivo;

    // Constructor
    public EntrenadorRepositorioJSON(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    @Override
    public List<Entrenador> getAll() {
        List<Entrenador> lista = new ArrayList<>();

        try {
            String contenido = Files.readString(Path.of(nombreArchivo));

            JsonArray datos = JsonParser.parseString(contenido)
                    .getAsJsonArray();

            for (int i = 0; i < datos.size(); i++) {
                JsonObject objeto = datos.get(i).getAsJsonObject();

                String idEntrenador = objeto.get("idEntrenador").getAsString().trim();
                String nombre = objeto.get("nombre").getAsString().trim();
                String especialidad = objeto.get("especialidad").getAsString().trim();
                String telefono = objeto.get("telefono").getAsString().trim();
                String correo = objeto.get("correo").getAsString().trim();
                BigDecimal precio = new BigDecimal(
                        objeto.get("precio").getAsString().trim().replace(",", ".")
                );
                LocalDate fechaDisponible = LocalDate.parse(
                        objeto.get("fechaDisponible").getAsString().trim()
                );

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
