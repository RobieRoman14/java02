package rob.dominio;

import rob.aplicacion.EntrenadorRepositorioFactory;
import rob.infraestructura.EntrenadorRepositorio;
import rob.presentacion.EntrenadorVentana;
import java.util.List;

public class App {
    public static void main(String[] args) {
        Configuracion config = new Configuracion();
        EntrenadorRepositorio repo = EntrenadorRepositorioFactory.get(config);
        List<Entrenador> lista = repo.getAll();

        if ("Ventana".equalsIgnoreCase(config.getTipoSalida())) {
            new EntrenadorVentana("Entrenadores (MySQL)", 900, 400).show(lista);
        } else {
            lista.forEach(e -> System.out.println(e.getIdEntrenador() + " - " + e.getNombre()));
        }
    }
}
