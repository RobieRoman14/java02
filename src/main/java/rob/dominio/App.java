package rob.dominio;

import rob.dominio.Entrenador;
import rob.infraestructura.EntrenadorRepositorioTXT;
import rob.infraestructura.EntrenadorRepositorioJSON;
import rob.presentacion.EntrenadorConsola;
import rob.presentacion.EntrenadorVentana;
import java.util.List;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        String nombreArchivo = args[0];
        int largoArchivo = nombreArchivo.length();
        int posicion = nombreArchivo.lastIndexOf(".");
        String tipoArchivo = nombreArchivo.substring(posicion + 1, largoArchivo).toUpperCase();

        List<Entrenador> lista = new ArrayList<>();

        switch (tipoArchivo) {
            case "TXT" -> {
                EntrenadorRepositorioTXT repo = new EntrenadorRepositorioTXT(nombreArchivo);
                lista = repo.getAll();
            }
            case "JSON" -> {
                EntrenadorRepositorioJSON repo = new EntrenadorRepositorioJSON(nombreArchivo);
                lista = repo.getAll();
            }
            default -> {
                throw new RuntimeException("El tipo de archivo no está contemplado");
            }
        }

        EntrenadorConsola consola = new EntrenadorConsola();
        consola.show(lista);

        EntrenadorVentana ventana = new EntrenadorVentana("Entrenadores", 800, 400);
        ventana.show(lista);
    }
}
