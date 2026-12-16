package rob.dominio;

import rob.infraestructura.EntrenadorRepositorioTXT;
import rob.infraestructura.EntrenadorRepositorioJSON;
import rob.infraestructura.SocioRepositorioTXT;
import rob.presentacion.EntrenadorConsola;
import rob.presentacion.EntrenadorVentana;
import rob.presentacion.SocioConsola;
import java.util.List;
import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        String nombreArchivo = args[0];
        int largoArchivo = nombreArchivo.length();
        int posicion = nombreArchivo.lastIndexOf(".");
        String tipoArchivo = nombreArchivo.substring(posicion + 1, largoArchivo).toUpperCase();

        boolean esSocio = nombreArchivo.toLowerCase().contains("socio");

        if (esSocio) {
            List<Socio> listaSocios = new ArrayList<>();

            switch (tipoArchivo) {
                case "TXT" -> {
                    SocioRepositorioTXT repo = new SocioRepositorioTXT(nombreArchivo);
                    listaSocios = repo.getAll();
                }
                default -> {
                    throw new RuntimeException("El tipo de archivo para socio no está contemplado: " + tipoArchivo);
                }
            }

            SocioConsola consola = new SocioConsola();
            consola.show(listaSocios);
        } else {
            List<Entrenador> listaEntrenadores = new ArrayList<>();

            switch (tipoArchivo) {
                case "TXT" -> {
                    EntrenadorRepositorioTXT repo = new EntrenadorRepositorioTXT(nombreArchivo);
                    listaEntrenadores = repo.getAll();
                }
                case "JSON" -> {
                    EntrenadorRepositorioJSON repo = new EntrenadorRepositorioJSON(nombreArchivo);
                    listaEntrenadores = repo.getAll();
                }
                default -> {
                    throw new RuntimeException("El tipo de archivo no está contemplado");
                }
            }

            EntrenadorConsola consola = new EntrenadorConsola();
            consola.show(listaEntrenadores);

            EntrenadorVentana ventana = new EntrenadorVentana("Entrenadores", 800, 400);
            ventana.show(listaEntrenadores);
        }
    }
}
