package rob.presentacion;

import rob.dominio.Entrenador;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class EntrenadorVentana {
    // Atributos
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public EntrenadorVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Métodos
    public void show(List<Entrenador> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Entrenador> lista) {
        // Creación de la ventana
        JFrame ventana = new JFrame(titulo);
        // Configuración de su geometría
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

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

        // Agregación de la tabla a la ventana
        JTable tabla = new JTable(modelo);
        JScrollPane panel = new JScrollPane(tabla);
        ventana.add(panel);
        ventana.setVisible(true);
    }
}
