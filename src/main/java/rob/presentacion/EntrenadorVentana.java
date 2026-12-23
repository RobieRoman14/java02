package rob.presentacion;

import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import rob.dominio.Entrenador;
import rob.infraestructura.EntrenadorRepositorio;

public class EntrenadorVentana {
    private final String titulo;
    private final int ancho;
    private final int alto;
    private final EntrenadorRepositorio repositorio;

    private final String[] columnas =
            {"ID", "Nombre", "Especialidad", "Telefono", "Correo", "Precio", "Fecha"};
    private final JTextField[] campos = new JTextField[7];
    private final DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
    private final JTable tabla = new JTable(modelo);
    private JFrame frame;

    public EntrenadorVentana(String titulo, int ancho, int alto, EntrenadorRepositorio repositorio) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
        this.repositorio = repositorio;
    }

    public void show() {
        SwingUtilities.invokeLater(() -> {
            frame = new JFrame(titulo);
            frame.setSize(ancho, alto);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new GridLayout(1, 2));
            frame.add(crearFormulario());
            frame.add(new JScrollPane(tabla));
            cargarTabla();
            frame.setVisible(true);
        });
    }

    private JPanel crearFormulario() {
        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));
        for (int i = 0; i < columnas.length; i++) {
            campos[i] = new JTextField();
            panel.add(new JLabel(columnas[i] + ":"));
            panel.add(campos[i]);
        }
        JButton btnGrabar = new JButton("Grabar");
        JButton btnBorrar = new JButton("Borrar");
        btnGrabar.addActionListener(e -> grabar());
        btnBorrar.addActionListener(e -> borrar());
        panel.add(btnGrabar);
        panel.add(btnBorrar);

        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.add(panel, BorderLayout.NORTH);
        return contenedor;
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Entrenador e : repositorio.getAll()) {
            modelo.addRow(new Object[]{
                e.getIdEntrenador(), e.getNombre(), e.getEspecialidad(),
                e.getTelefono(), e.getCorreo(), e.getPrecio(), e.getFechaDisponible()
            });
        }
    }

    private void grabar() {
        try {
            repositorio.grabar(new Entrenador(
                    texto(0), texto(1), texto(2), texto(3), texto(4),
                    new BigDecimal(texto(5)), LocalDate.parse(texto(6))));
            cargarTabla();
            for (JTextField campo : campos) campo.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "No se pudo grabar: " + ex.getMessage());
        }
    }

    private void borrar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(frame, "Seleccione un entrenador de la tabla");
            return;
        }
        try {
            repositorio.borrar(modelo.getValueAt(fila, 0).toString());
            cargarTabla();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "No se pudo borrar: " + ex.getMessage());
        }
    }

    private String texto(int i) {
        return campos[i].getText().trim();
    }
}
