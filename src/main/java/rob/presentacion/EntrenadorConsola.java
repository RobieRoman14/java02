
package rob.presentacion;

import rob.dominio.Entrenador;
import java.util.List;

public class EntrenadorConsola {

    public void show(List<Entrenador> lista) {

        int contador = 0;

        for (Entrenador entrenador : lista) {

            contador++;

            System.out.println(" " + contador + ")" +
                    " " + entrenador.getIdEntrenador() +
                    " " + entrenador.getNombre() +
                    " " + entrenador.getEspecialidad() +
                    " " + entrenador.getTelefono() +
                    " " + entrenador.getCorreo() +
                    " " + entrenador.getPrecio() +
                    " " + entrenador.getFechaDisponible()
            );

        }
    }
}
