
package rob.infraestructura;
import java.math.BigDecimal;
import rob.dominio.Entrenador;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
public class EntrenadorRepositorioTXT {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public EntrenadorRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    public List<Entrenador> getAll() {
        List<Entrenador> lista = new ArrayList<>();

        try {
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {
                String[] campos = fila.split(";", -1);

                String idEntrenador = campos[0];
                String nombre = campos[1];
                String especialidad = campos[2];
                String telefono = campos[3];
                String correo = campos[4];
                BigDecimal precio = new BigDecimal(campos[5].trim().replace(",", "."));
                LocalDate fechaDisponible = LocalDate.parse(campos[6].trim());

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
            String mensaje = "Error al leer archivo TXT : " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
