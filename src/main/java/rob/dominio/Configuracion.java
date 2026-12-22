package rob.dominio;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.Path;

public class Configuracion {
    private static final String ARCHIVOCONFIG = "config.json";
    private final String tipoEntrada;
    private final String tipoSalida;
    private final String nombreArchivo;
    private final String plantillaHTML;
    private final String dbUrl;
    private final String dbUser;
    private final String dbPassword;

    public Configuracion() {
        try {
            String contenido = Files.readString(Path.of(ARCHIVOCONFIG));
            JsonObject fila = JsonParser.parseString(contenido).getAsJsonObject();
            this.tipoEntrada = fila.get("tipoEntrada").getAsString();
            this.tipoSalida = fila.get("tipoSalida").getAsString();
            this.nombreArchivo = fila.get("nombreArchivo").getAsString();
            this.plantillaHTML = fila.get("plantillaHTML").getAsString();
            this.dbUrl = fila.get("DBUrl").getAsString();
            this.dbUser = fila.get("DBUser").getAsString();
            this.dbPassword = fila.get("DBPassword").getAsString();
        } catch (Exception e) {
            throw new RuntimeException("Error al leer el archivo de configuracion", e);
        }
    }

    public String getTipoEntrada() { return tipoEntrada; }
    public String getTipoSalida() { return tipoSalida; }
    public String getNombreArchivo() { return nombreArchivo; }
    public String getPlantillaHTML() { return plantillaHTML; }
    public String getDBUrl() { return dbUrl; }
    public String getDBUser() { return dbUser; }
    public String getDBPass() { return dbPassword; }
}
