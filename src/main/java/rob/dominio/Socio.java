
package rob.dominio;

public class Socio {

    // Atributos
    private String cedula;
    private String nombre;
    private String email;

    // Constructor
    public Socio(String cedula, String nombre, String email) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.email = email;
    }

    // Metodos get
    public String getCedula() {
        return this.cedula;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getEmail() {
        return this.email;
    }
}
