package rob.presentacion;

import rob.dominio.Socio;
import java.util.List;

public class SocioConsola {

    //Atributos
    //Constructor
    //Métodos

    public void show(List<Socio> lista) {
        int contador = 0;

        for (Socio socio : lista) {
            contador++;
            System.out.println(" " + contador + ")" +
                    " " + socio.getCedula() +
                    " " + socio.getNombre() +
                    " " + socio.getEmail());
        }
    }
}
