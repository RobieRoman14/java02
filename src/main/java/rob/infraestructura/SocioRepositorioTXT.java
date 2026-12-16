package rob.infraestructura;

import rob.dominio.Socio;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class SocioRepositorioTXT {

    // Atributos
    private String nombreArchivo;

    // Constructor
    public SocioRepositorioTXT(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    // Métodos
    public List<Socio> getAll() {
        List<Socio> lista = new ArrayList<>();

        try {
            List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));

            for (String fila : contenido) {
                String[] campos = fila.split(";");

                String cedula = campos[0];
                String nombre = campos[1];
                String email = campos[2];

                Socio socio = new Socio(cedula, nombre, email);
                lista.add(socio);
            }

            return lista;

        } catch (Exception e) {
            String mensaje = "Error al leer archivo TXT : " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
