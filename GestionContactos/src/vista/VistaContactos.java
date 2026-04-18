package vista;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.io.File;
import java.io.FileWriter;

public class VistaContactos extends JFrame {

    private static final long serialVersionUID = 1L;

    private JPanel contentPane;
    private JTabbedPane tabbedPane;

    private JTextField txtNombre;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTable table;
    private DefaultTableModel modelo;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VistaContactos frame = new VistaContactos();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VistaContactos() {
        setTitle("Gestión de Contactos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 900, 600);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setBounds(10, 10, 860, 520);
        contentPane.add(tabbedPane);

        // ===== PANEL CONTACTOS =====
        JPanel panelContactos = new JPanel();
        panelContactos.setLayout(null);
        tabbedPane.addTab("Contactos", null, panelContactos, null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(20, 20, 80, 25);
        panelContactos.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(100, 20, 200, 25);
        panelContactos.add(txtNombre);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(20, 60, 80, 25);
        panelContactos.add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(100, 60, 200, 25);
        panelContactos.add(txtTelefono);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(20, 100, 80, 25);
        panelContactos.add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(100, 100, 200, 25);
        panelContactos.add(txtCorreo);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(320, 20, 100, 25);
        panelContactos.add(btnAgregar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(320, 60, 100, 25);
        panelContactos.add(btnEliminar);

        JButton btnExportar = new JButton("Exportar CSV");
        btnExportar.setBounds(450, 20, 150, 25);
        panelContactos.add(btnExportar);

        // ===== TABLA =====
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(20, 150, 800, 250);
        panelContactos.add(scrollPane);

        modelo = new DefaultTableModel();
        modelo.addColumn("Nombre");
        modelo.addColumn("Teléfono");
        modelo.addColumn("Correo");

        table = new JTable(modelo);

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(modelo);
        table.setRowSorter(sorter);

        scrollPane.setViewportView(table);

        // ===== MENÚ CLIC DERECHO =====
        JPopupMenu menu = new JPopupMenu();
        JMenuItem eliminarItem = new JMenuItem("Eliminar");
        menu.add(eliminarItem);
        table.setComponentPopupMenu(menu);

        eliminarItem.addActionListener(e -> {
            int fila = table.getSelectedRow();
            if (fila >= 0) {
                modelo.removeRow(fila);
            }
        });

        // ===== BARRA PROGRESO =====
        JProgressBar progressBar = new JProgressBar();
        progressBar.setBounds(20, 420, 800, 20);
        panelContactos.add(progressBar);

        // ===== EVENTO AGREGAR =====
        btnAgregar.addActionListener(e -> {
            String nombre = txtNombre.getText();
            String telefono = txtTelefono.getText();
            String correo = txtCorreo.getText();

            if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Complete todos los campos");
            } else {
                modelo.addRow(new Object[]{nombre, telefono, correo});

                txtNombre.setText("");
                txtTelefono.setText("");
                txtCorreo.setText("");

                progressBar.setValue(0);
                progressBar.setValue(100);

                JOptionPane.showMessageDialog(null, "Contacto agregado");
            }
        });

        // ENTER PARA AGREGAR
        txtNombre.addActionListener(e -> btnAgregar.doClick());

        // ===== ELIMINAR =====
        btnEliminar.addActionListener(e -> {
            int fila = table.getSelectedRow();
            if (fila >= 0) {
                modelo.removeRow(fila);
                JOptionPane.showMessageDialog(null, "Contacto eliminado");
            } else {
                JOptionPane.showMessageDialog(null, "Seleccione un contacto");
            }
        });

        // ===== EXPORTAR CSV (CORREGIDO) =====
        btnExportar.addActionListener(e -> {
            try {
                // Crear carpeta automáticamente
                File carpeta = new File("C:\\gestionContactos");
                if (!carpeta.exists()) {
                    carpeta.mkdir();
                }

                FileWriter writer = new FileWriter("C:\\gestionContactos\\contactos.csv");

                for (int i = 0; i < modelo.getRowCount(); i++) {
                    writer.write(
                        modelo.getValueAt(i, 0) + "," +
                        modelo.getValueAt(i, 1) + "," +
                        modelo.getValueAt(i, 2) + "\n"
                    );
                }

                writer.close();

                JOptionPane.showMessageDialog(null, 
                    "Archivo exportado en C:\\gestionContactos\\contactos.csv");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error al exportar");
                ex.printStackTrace();
            }
        });

        // ===== PANEL ESTADÍSTICAS =====
        JPanel panelEstadisticas = new JPanel();
        panelEstadisticas.setLayout(null);
        tabbedPane.addTab("Estadísticas", null, panelEstadisticas, null);

        JLabel lblEst = new JLabel("Total de contactos:");
        lblEst.setBounds(20, 20, 200, 25);
        panelEstadisticas.add(lblEst);
    }
}