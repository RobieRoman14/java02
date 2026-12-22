package rob.infraestructura;

import rob.dominio.Configuracion;
import rob.dominio.Entrenador;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EntrenadorRepositorioDB implements EntrenadorRepositorio {
    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;

    public EntrenadorRepositorioDB(Configuracion config) {
        this.dbUrl = config.getDBUrl();
        this.dbUser = config.getDBUser();
        this.dbPassword = config.getDBPass();
    }

    @Override
    public List<Entrenador> getAll() {
        List<Entrenador> lista = new ArrayList<>();
        String sql = "SELECT id_entrenador, nombre, especialidad, telefono, correo, precio, fecha_disponible FROM entrenador";
        try (Connection conn = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Entrenador(
                    rs.getString("id_entrenador"),
                    rs.getString("nombre"),
                    rs.getString("especialidad"),
                    rs.getString("telefono"),
                    rs.getString("correo"),
                    rs.getBigDecimal("precio"),
                    rs.getDate("fecha_disponible").toLocalDate()
                ));
            }
            return lista;
        } catch (Exception e) {
            throw new RuntimeException("Error al leer base de datos: " + e.getMessage(), e);
        }
    }
}
