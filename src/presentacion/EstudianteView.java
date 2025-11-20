package presentacion;

import datos.models.Estudiante;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import logica_negocio.EstudianteService;

public class EstudianteView extends JFrame {
    private final EstudianteService service = new EstudianteService();
    private String estudianteId = null;

    // Componentes de UI
    private JTextField txtNombre;
    private JTextField txtEdad;
    private final JTable table;
    private final DefaultTableModel tableModel;

    public EstudianteView() {
        setTitle("CRUD Estudiantes (Java Swing)");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(103, 58, 183));
        JLabel titleLabel = new JLabel("CRUD Estudiantes");
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);


        JPanel bodyPanel = new JPanel();
        bodyPanel.setLayout(new BoxLayout(bodyPanel, BoxLayout.Y_AXIS));
        bodyPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Formulario"));
        
        formPanel.add(new JLabel("Nombre del Estudiante:"));
        txtNombre = new JTextField();
        formPanel.add(txtNombre);

        formPanel.add(new JLabel("Edad del Estudiante:"));
        txtEdad = new JTextField();
        formPanel.add(txtEdad);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(103, 58, 183));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.addActionListener(e -> guardarEstudiante());
        
        JPanel btnPanel = new JPanel(new BorderLayout());
        btnPanel.add(btnGuardar, BorderLayout.CENTER);
        
        formPanel.add(new JLabel(""));
        formPanel.add(btnPanel);

        bodyPanel.add(formPanel);
        bodyPanel.add(Box.createVerticalStrut(20));


        String[] columnNames = {"ID", "Nombre", "Edad"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Estudiantes"));
        bodyPanel.add(scrollPane);

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnEditar = new JButton("Editar Selección");
        btnEditar.setBackground(Color.ORANGE);
        btnEditar.addActionListener(e -> cargarParaEditar());

        JButton btnBorrar = new JButton("Borrar Selección");
        btnBorrar.setBackground(Color.RED);
        btnBorrar.setForeground(Color.WHITE);
        btnBorrar.addActionListener(e -> borrarEstudiante());

        actionPanel.add(btnEditar);
        actionPanel.add(btnBorrar);
        bodyPanel.add(actionPanel);

        add(bodyPanel, BorderLayout.CENTER);

        refreshTable();
    }

    private void guardarEstudiante() {
        try {
            if (estudianteId != null) {
                service.modify(estudianteId, txtNombre.getText(), txtEdad.getText());
                JOptionPane.showMessageDialog(this, "Estudiante actualizado correctamente.");
            } else {
                service.add(txtNombre.getText(), txtEdad.getText());
                JOptionPane.showMessageDialog(this, "Estudiante agregado correctamente.");
            }
            
            estudianteId = null;
            txtNombre.setText("");
            txtEdad.setText("");
            
            refreshTable();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        
        List<Estudiante> lista = service.list();
        
        for (Estudiante e : lista) {
            Object[] row = {e.getId(), e.getNombres(), e.getEdad()};
            tableModel.addRow(row);
        }
    }

    private void cargarParaEditar() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String id = (String) tableModel.getValueAt(selectedRow, 0);
            String nombre = (String) tableModel.getValueAt(selectedRow, 1);
            int edad = (int) tableModel.getValueAt(selectedRow, 2);

            estudianteId = id;
            txtNombre.setText(nombre);
            txtEdad.setText(String.valueOf(edad));
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla para editar.");
        }
    }

    private void borrarEstudiante() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            String id = (String) tableModel.getValueAt(selectedRow, 0);
            
            int confirm = JOptionPane.showConfirmDialog(this, "¿Estás seguro de borrar este estudiante?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                service.delete(id);
                refreshTable();
                
                if (id.equals(estudianteId)) {
                    estudianteId = null;
                    txtNombre.setText("");
                    txtEdad.setText("");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla para borrar.");
        }
    }
}