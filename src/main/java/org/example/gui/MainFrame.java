package org.example.gui;

import com.formdev.flatlaf.FlatDarkLaf;
import org.example.jdbc.ReleaseDAO;
import org.example.model.Release;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame{
    private JTextField txtName, txtIsrc, txtGenre, txtCoverPath, txtDuration, txtEarnings;
    private JSpinner spReleaseDate;
    private JButton btnSave, btnDelete, btnUpdate, btnSelectCover;
    private JTable table;
    private DefaultTableModel tableModel;
    private ReleaseDAO releaseDAO;
    private String selectedCoverPath = "";
    private JLabel lblCoverPreview;

    public MainFrame() {
        releaseDAO = new ReleaseDAO();
        frameConfiguration();
        initComponents();
        setupEvents();
        refreshTable();
    }

    private void frameConfiguration() {
        setTitle("LA BÓVEDA - Gestión de lanzamientos");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));
    }

    private void initComponents() {
        // INSTANCIACIÓN DE COMPONENTES

        // Portada Álbum
        lblCoverPreview = new JLabel("No Cover");
        lblCoverPreview.setHorizontalAlignment(SwingConstants.CENTER);
        lblCoverPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblCoverPreview.setPreferredSize(new Dimension(150, 150));

        txtName = new JTextField();
        txtIsrc = new JTextField();
        txtGenre = new JTextField();
        txtDuration = new JTextField();
        txtEarnings = new JTextField();

        // Configuración spinner para las fechas
        spReleaseDate = new JSpinner(new SpinnerDateModel());
        spReleaseDate.setEditor(new JSpinner.DateEditor(spReleaseDate, "dd-MM-yyyy"));

        // Panel de botones
        btnSave = new JButton("Guardar");
        btnSave.setBackground(new Color(46, 204, 113)); // Verde
        btnSave.setForeground(Color.WHITE);

        btnUpdate = new JButton("Modificar");
        btnUpdate.setBackground(new Color(52, 152, 219)); // Azul
        btnUpdate.setForeground(Color.WHITE);

        btnDelete = new JButton("Eliminar");
        btnDelete.setBackground(new Color(231, 76, 60)); // Rojo
        btnDelete.setForeground(Color.WHITE);

        btnSelectCover = new JButton("Browse Cover...");
        btnSelectCover.setBackground(new Color(231, 167, 72)); // Rojo
        btnSelectCover.setForeground(Color.WHITE);

        // Añadiendo el panel
        JPanel panelForm = new JPanel(new GridLayout(4, 4, 15, 15));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del Lanzamiento"));

        // Fila 1
        panelForm.add(createLabel("Nombre: "));
        panelForm.add(txtName);
        panelForm.add(createLabel("ISRC: "));
        panelForm.add(txtIsrc);

        // Fila 2
        panelForm.add(createLabel("Género"));
        panelForm.add(txtGenre);
        panelForm.add(createLabel("Fecha Lanzamiento"));
        panelForm.add(spReleaseDate);

        // Fila 3
        panelForm.add(createLabel("Duración"));
        panelForm.add(txtDuration);
        panelForm.add(createLabel("Earnings (€):"));
        panelForm.add(txtEarnings);

        // Fila 4
        panelForm.add(createLabel("Portada"));
        panelForm.add(btnSelectCover);
        panelForm.add(new JLabel(""));
        panelForm.add(new JLabel(""));

        // Panel de botones de acción (Parte hecha con IA)

        JPanel panelActions = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnSave.setPreferredSize(new Dimension(150, 40));
        btnUpdate.setPreferredSize(new Dimension(150, 40));
        btnDelete.setPreferredSize(new Dimension(150, 40));

        panelActions.add(btnSave);
        panelActions.add(btnUpdate);
        panelActions.add(btnDelete);

        // Cambio: Contenedor norte que junta Formulario + Botones
        JPanel northContainer = new JPanel(new BorderLayout());
        northContainer.add(panelForm, BorderLayout.CENTER);
        northContainer.add(panelActions, BorderLayout.SOUTH);
        northContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(northContainer, BorderLayout.NORTH);

        // --- 4. TABLA DE DATOS ---
        // Cambio: Definimos un modelo de tabla con nombres de columnas claros
        String[] columns = {"Cover", "ID", "Nombre", "Fecha", "Género", "ISRC", "Duración", "Ingresos"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public Class<?> getColumnClass(int column) {
                if (column == 0) return ImageIcon.class;
                return Object.class;
            }
        };

        table = new JTable(tableModel);
        table.setRowHeight(60);
        table.getColumnModel().getColumn(0).setPreferredWidth(60);
        table.getColumnModel().getColumn(1).setPreferredWidth(20);
        table.getColumnModel().getColumn(1).setMaxWidth(60);
        table.getColumnModel().getColumn(0).setCellRenderer(new ImageRender());

        JScrollPane scrollPane = new JScrollPane(table);
        // Cambio: Título para la zona de la tabla
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registros en La Bóveda"));
        add(scrollPane, BorderLayout.CENTER);
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setHorizontalAlignment(SwingConstants.RIGHT);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        return label;
    }

    private ImageIcon getScaledIcon(String path, int size) {
        if (path == null || path.isEmpty()) return null;
        try {
            ImageIcon icon = new ImageIcon(path);
            Image img = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
            return new ImageIcon(img);
        } catch (Exception e) {
            return null;
        }
    }

    private void setupEvents() {
        // SELECCIONAR PORTADA
        btnSelectCover.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

            int result = chooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                selectedCoverPath = chooser.getSelectedFile().getAbsolutePath();
                btnSelectCover.setText("Imágen seleccionada");
                btnSelectCover.setBackground(new Color(46, 204, 113));
            }
        });

        // GUARDAR (Hecho con IA)
        btnSave.addActionListener(e -> {
            try {
                // 1. Validar que no haya campos vacíos (mínimo nombre e ISRC)
                if (txtName.getText().isEmpty() || txtIsrc.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Por favor, rellena Nombre e ISRC", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // 2. Capturar la fecha del Spinner
                java.util.Date date = (java.util.Date) spReleaseDate.getValue();
                java.time.LocalDate localDate = date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();

                // 3. Crear el objeto Release con los datos de la interfaz
                org.example.model.Release newRelease = new org.example.model.Release(
                        0, // El ID lo pone MySQL solo
                        txtName.getText(),
                        localDate,
                        txtGenre.getText(),
                        txtIsrc.getText(),
                        selectedCoverPath,
                        Double.parseDouble(txtDuration.getText()),
                        new java.math.BigDecimal(txtEarnings.getText())
                );

                // 4. Llamar al DAO para guardar en la base de datos
                releaseDAO.save(newRelease);

                // 5. Feedback y limpieza
                JOptionPane.showMessageDialog(this, "¡Lanzamiento guardado en La Bóveda!");
                clearFields(); // Método para vaciar los cuadritos
                refreshTable();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Duración o Ingresos deben ser números válidos", "Error de formato", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // ELIMINAR (Hecho con IA)
        btnDelete.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Selecciona una fila en la tabla");
                return;
            }

            // Sacamos el ID de la columna 0
            int id = (int) tableModel.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(this, "¿Borrar este lanzamiento?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                releaseDAO.delete(id); // Llama al método que creamos en el DAO
                refreshTable();        // Actualiza la tabla automáticamente
                JOptionPane.showMessageDialog(this, "Eliminado.");
            }
        });
    }

    private void clearFields() {
        txtName.setText("");
        txtIsrc.setText("");
        txtGenre.setText("");
        txtDuration.setText("");
        txtEarnings.setText("");
        selectedCoverPath = "";
        btnSelectCover.setText("Browse Cover...");
        btnSelectCover.setBackground(null);
    }

    private void refreshTable() {
        try {
            tableModel.setRowCount(0);

            List<Release> releases = releaseDAO.findAll();

            for (Release r: releases) {
                Object[] row = {
                        getScaledIcon(r.getCoverArtPath(), 55),
                        r.getId(),
                        r.getName(),
                        r.getReleaseDate(),
                        r.getGenre(),
                        r.getIsrc(),
                        r.getDuration(),
                        r.getEarnings()
                };
                tableModel.addRow(row);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar la tabla " + e.getMessage());
        }
    }

}
