package rob.infraestructura;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import rob.dominio.Configuracion;
import rob.dominio.Entrenador;

public class EntrenadorRepositorioDB implements EntrenadorRepositorio {

    private String DBUrl;
    private String DBUser;
    private String DBPassword;

    private String sqlConsulta = "SELECT id_entrenador, nombre, especialidad, telefono, correo, precio, fecha_disponible FROM entrenador;";
    private String sqlConsultaPorCodigo = "SELECT 1 FROM entrenador WHERE id_entrenador = ?;";
    private String sqlInsert = "INSERT INTO entrenador VALUES (?, ?, ?, ?, ?, ?, ?);";
    private String sqlDelete = "DELETE FROM entrenador WHERE id_entrenador = ?;";

    // Constructor
    public EntrenadorRepositorioDB(Configuracion config) {
        this.DBUrl = config.getDBUrl();
        this.DBUser = config.getDBUser();
        this.DBPassword = config.getDBPass();
    }

    // Consulta todos los entrenadores de la tabla
    @Override
    public List<Entrenador> getAll() {
        List<Entrenador> lista = new ArrayList<>();
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
                 Statement stm = conn.createStatement();
                 ResultSet res = stm.executeQuery(sqlConsulta)) {

                while (res.next()) {
                    String id = res.getString("id_entrenador");
                    String nombre = res.getString("nombre");
                    String especialidad = res.getString("especialidad");
                    String telefono = res.getString("telefono");
                    String correo = res.getString("correo");

                    BigDecimal precio = res.getBigDecimal("precio");
                    java.sql.Date sqlFecha = res.getDate("fecha_disponible");
                    LocalDate fechaDisponible = (sqlFecha != null) ? sqlFecha.toLocalDate() : null;

                    Entrenador entrenador = new Entrenador(
                            id,
                            nombre,
                            especialidad,
                            telefono,
                            correo,
                            precio,
                            fechaDisponible
                    );
                    lista.add(entrenador);
                }
            }
            return lista;
        } catch (Exception e) {
            String mensaje = "Error al leer base de datos: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    // Consulta si existe un codigo en la tabla de entrenador
    private boolean existe(String id) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
                 PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo)) {

                stm.setString(1, id);
                try (ResultSet res = stm.executeQuery()) {
                    return res.next();
                }
            }
        } catch (Exception e) {
            String mensaje = "Error al consultar si existe un id en la base: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    // Operacion de insert a la tabla de entrenador
    public boolean grabar(Entrenador entrenador) {
        // Validar si ya existe el id del entrenador
        if (existe(entrenador.getIdEntrenador())) {
            throw new RuntimeException("Error: El id del entrenador ya existe.");
        }

        // Insertar el entrenador
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
                 PreparedStatement stm = conn.prepareStatement(sqlInsert)) {

                stm.setString(1, entrenador.getIdEntrenador());
                stm.setString(2, entrenador.getNombre());
                stm.setString(3, entrenador.getEspecialidad());
                stm.setString(4, entrenador.getTelefono());
                stm.setString(5, entrenador.getCorreo());
                stm.setBigDecimal(6, entrenador.getPrecio());
                if (entrenador.getFechaDisponible() != null) {
                    stm.setDate(7, java.sql.Date.valueOf(entrenador.getFechaDisponible()));
                } else {
                    stm.setNull(7, java.sql.Types.DATE);
                }

                int noFilas = stm.executeUpdate();
                return noFilas > 0;
            }
        } catch (Exception e) {
            String mensaje = "Error al insertar el entrenador en la base: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }

    // Borra un entrenador por su id
    @Override
    public boolean borrar(String id) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
                 PreparedStatement stm = conn.prepareStatement(sqlDelete)) {

                stm.setString(1, id);
                return stm.executeUpdate() > 0;
            }
        } catch (Exception e) {
            String mensaje = "Error al borrar el entrenador: " + e.getMessage();
            throw new RuntimeException(mensaje, e);
        }
    }
}
