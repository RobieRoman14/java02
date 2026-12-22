package rob.infraestructura;

import rob.dominio.Entrenador;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EntrenadorRepositorioTXT implements EntrenadorRepositorio {

    private final String nombreArchivo;

    public EntrenadorRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    @Override
    public List<Entrenador> getAll() {
        List<Entrenador> lista = new ArrayList<>();

        try {
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {
                if (fila == null || fila.isBlank()) {
                    continue;
                }

                String[] campos = fila.split(";", -1);

                String idEntrenador = campos[0].trim();
                String nombre = campos[1].trim();
                String especialidad = campos[2].trim();
                String telefono = campos[3].trim();
                String correo = campos[4].trim();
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
