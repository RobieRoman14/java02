package rob.presentacion;

import rob.dominio.Entrenador;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class EntrenadorVentana {
    private final String titulo;
    private final int ancho;
    private final int alto;

    public EntrenadorVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    public void show(List<Entrenador> lista) {
        SwingUtilities.invokeLater(() -> {
            String[] cols = {"ID", "Nombre", "Especialidad", "Telefono", "Correo", "Precio", "Fecha"};
            DefaultTableModel modelo = new DefaultTableModel(cols, 0);
            for (Entrenador e : lista) {
                modelo.addRow(new Object[]{
                    e.getIdEntrenador(), e.getNombre(), e.getEspecialidad(),
                    e.getTelefono(), e.getCorreo(), e.getPrecio(), e.getFechaDisponible()
                });
            }
            JFrame frame = new JFrame(titulo);
            frame.setSize(ancho, alto);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.add(new JScrollPane(new JTable(modelo)));
            frame.setVisible(true);
        });
    }
}
