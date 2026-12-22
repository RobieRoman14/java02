package rob.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Entrenador {
    private final String idEntrenador;
    private final String nombre;
    private final String especialidad;
    private final String telefono;
    private final String correo;
    private final BigDecimal precio;
    private final LocalDate fechaDisponible;

    public Entrenador(String idEntrenador, String nombre, String especialidad,
                      String telefono, String correo, BigDecimal precio, LocalDate fechaDisponible) {
        this.idEntrenador = idEntrenador;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.telefono = telefono;
        this.correo = correo;
        this.precio = precio;
        this.fechaDisponible = fechaDisponible;
    }

    public String getIdEntrenador() { return idEntrenador; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public BigDecimal getPrecio() { return precio; }
    public LocalDate getFechaDisponible() { return fechaDisponible; }
}
