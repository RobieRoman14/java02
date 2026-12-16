
package rob.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Entrenador {

    // Atributos
    private int idEntrenador;
    private String nombre;
    private String especialidad;
    private String telefono;
    private String correo;
    private BigDecimal precio;
    private LocalDate fechaDisponible;

    // Constructor
    public Entrenador(
            String idEntrenador,
            String nombre,
            String especialidad,
            String telefono,
            String correo,
            String precio,
            String fechaDisponible)
    {
        int idINT = Integer.parseInt(idEntrenador);
        this.idEntrenador = idINT;

        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.correo = correo;

        BigDecimal precioBD = new BigDecimal(precio);
        this.precio = precioBD;

        LocalDate fechaLD = LocalDate.parse(fechaDisponible);
        this.fechaDisponible = fechaLD;
    }

    // Métodos getters
    public int getIdEntrenador() {
        return idEntrenador;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public LocalDate getFechaDisponible() {
        return fechaDisponible;
    }
}
