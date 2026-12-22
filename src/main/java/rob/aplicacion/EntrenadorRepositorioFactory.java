package rob.aplicacion;

import rob.dominio.Configuracion;
import rob.infraestructura.EntrenadorRepositorio;
import rob.infraestructura.EntrenadorRepositorioDB;

public class EntrenadorRepositorioFactory {
    public static EntrenadorRepositorio get(Configuracion config) {
        return switch (config.getTipoEntrada()) {
            case "DB" -> new EntrenadorRepositorioDB(config);
            default -> throw new RuntimeException("El tipo de archivo no esta contemplado");
        };
    }
}
