package rob.dominio;

import rob.aplicacion.EntrenadorRepositorioFactory;
import rob.infraestructura.EntrenadorRepositorio;
import rob.presentacion.EntrenadorVentana;

public class App {
    public static void main(String[] args) {
        Configuracion config = new Configuracion();
        EntrenadorRepositorio repo = EntrenadorRepositorioFactory.get(config);

        if ("Ventana".equalsIgnoreCase(config.getTipoSalida())) {
            new EntrenadorVentana("Entrenadores (MySQL)", 1100, 400, repo).show();
        } else {
            repo.getAll().forEach(e -> System.out.println(e.getIdEntrenador() + " - " + e.getNombre()));
        }
    }
}
