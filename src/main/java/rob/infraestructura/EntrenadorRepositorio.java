package rob.infraestructura;

import java.util.List;
import rob.dominio.Entrenador;

public interface EntrenadorRepositorio {
    List<Entrenador> getAll();

    default boolean grabar(Entrenador entrenador) {
        throw new UnsupportedOperationException("No permite grabar");
    }

    default boolean borrar(String id) {
        throw new UnsupportedOperationException("No permite borrar");
    }
}
