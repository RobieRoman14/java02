package rob.presentacion;

import rob.dominio.Entrenador;
import java.util.List;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class EntrenadorTabla {
    // Atributos
    private JScrollPane panel;

    // Constructores
    public EntrenadorTabla(List<Entrenador> lista) {
        // Configurar las columnas para la tabla
        String[] columnas = {
            "Id Entrenador",
            "Nombre",
            "Especialidad",
            "Telefono",
            "Correo",
            "Precio",
            "Fecha Disponible"
        };

        // Configuración del modelo de datos para la tabla
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        for (Entrenador entrenador : lista) {
            Object[] fila = {
                entrenador.getIdEntrenador(),
                entrenador.getNombre(),
                entrenador.getEspecialidad(),
                entrenador.getTelefono(),
                entrenador.getCorreo(),
                entrenador.getPrecio(),
                entrenador.getFechaDisponible()
            };
            modelo.addRow(fila);
        }

        // Creación de la tabla
        JTable tabla = new JTable(modelo);
        panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() {
        return panel;
    }
}
