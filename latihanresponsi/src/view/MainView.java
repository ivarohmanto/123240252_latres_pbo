package view;

import controller.KandidatController;
import model.Kandidat;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.List;

public class MainView extends JFrame {

    private JTextField tfName, tfWriting, tfCoding, tfInterview;
    private JComboBox<String> cbPath;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private final KandidatController controller;
    private int selectedId = -1;
    private static final DecimalFormat DF = new DecimalFormat("#.##");

    public MainView() {
        controller = new KandidatController();
        initComponents();
        loadTable();
    }

    private void initComponents() {
        setTitle("PT. OOP – Sistem Rekrutmen Magang");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        setResizable(false);
        add(buildTablePanel(), BorderLayout.CENTER);
        add(buildFormPanel(), BorderLayout.EAST);
        pack();
        setLocationRelativeTo(null);
    }

    private JScrollPane buildTablePanel() {
        String[] columns = {"ID", "Name", "Path", "Writing", "Coding", "Interview", "Score", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) populateFormFromTable();
        });

        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(620, 340));
        return sp;
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 4, 4, 4);
        gbc.fill   = GridBagConstraints.HORIZONTAL;
        gbc.gridx  = 0;

        gbc.gridy = 0; panel.add(new JLabel("Name"), gbc);
        gbc.gridy = 1; tfName = new JTextField(16); panel.add(tfName, gbc);

        gbc.gridy = 2; panel.add(new JLabel("Path"), gbc);
        gbc.gridy = 3; cbPath = new JComboBox<>(new String[]{"Android Dev", "Web Dev"}); panel.add(cbPath, gbc);

        gbc.gridy = 4; panel.add(new JLabel("Writing"), gbc);
        gbc.gridy = 5; tfWriting = new JTextField(16); panel.add(tfWriting, gbc);

        gbc.gridy = 6; panel.add(new JLabel("Coding"), gbc);
        gbc.gridy = 7; tfCoding = new JTextField(16); panel.add(tfCoding, gbc);

        gbc.gridy = 8; panel.add(new JLabel("Interview"), gbc);
        gbc.gridy = 9; tfInterview = new JTextField(16); panel.add(tfInterview, gbc);

        gbc.gridy = 10; panel.add(Box.createVerticalStrut(10), gbc);

        btnAdd    = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear  = new JButton("Clear");

        gbc.gridy = 11; panel.add(btnAdd,    gbc);
        gbc.gridy = 12; panel.add(btnUpdate, gbc);
        gbc.gridy = 13; panel.add(btnDelete, gbc);
        gbc.gridy = 14; panel.add(btnClear,  gbc);

        btnAdd.addActionListener(e    -> handleAdd());
        btnUpdate.addActionListener(e -> handleUpdate());
        btnDelete.addActionListener(e -> handleDelete());
        btnClear.addActionListener(e  -> clearForm());

        return panel;
    }

    private void loadTable() {
        tableModel.setRowCount(0);
        for (Kandidat k : controller.getAllKandidat()) {
            tableModel.addRow(new Object[]{
                k.getId(), k.getName(), k.getPath(),
                DF.format(k.getWriting()), DF.format(k.getCoding()),
                DF.format(k.getInterview()), DF.format(k.hitungScore()),
                k.getStatus()
            });
        }
    }

    private void populateFormFromTable() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        selectedId = (int) tableModel.getValueAt(row, 0);
        tfName.setText(tableModel.getValueAt(row, 1).toString());
        cbPath.setSelectedItem(tableModel.getValueAt(row, 2).toString());
        tfWriting.setText(tableModel.getValueAt(row, 3).toString());
        tfCoding.setText(tableModel.getValueAt(row, 4).toString());
        tfInterview.setText(tableModel.getValueAt(row, 5).toString());
    }

    private void handleAdd() {
        try {
            boolean ok = controller.tambahKandidat(
                tfName.getText(),
                cbPath.getSelectedItem().toString(),
                parseNilai(tfWriting.getText(), "Writing"),
                parseNilai(tfCoding.getText(), "Coding"),
                parseNilai(tfInterview.getText(), "Interview")
            );
            if (ok) { showInfo("Kandidat berhasil ditambahkan!"); loadTable(); clearForm(); }
            else showError("Gagal menambahkan kandidat.");
        } catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void handleUpdate() {
        if (selectedId <= 0) { showError("Pilih kandidat yang akan diupdate."); return; }
        try {
            boolean ok = controller.updateKandidat(
                selectedId, tfName.getText(),
                cbPath.getSelectedItem().toString(),
                parseNilai(tfWriting.getText(), "Writing"),
                parseNilai(tfCoding.getText(), "Coding"),
                parseNilai(tfInterview.getText(), "Interview")
            );
            if (ok) { showInfo("Kandidat berhasil diupdate!"); loadTable(); clearForm(); }
            else showError("Gagal mengupdate kandidat.");
        } catch (IllegalArgumentException ex) { showError(ex.getMessage()); }
    }

    private void handleDelete() {
        if (selectedId <= 0) { showError("Pilih kandidat yang akan dihapus."); return; }
        int confirm = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus kandidat ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean ok = controller.deleteKandidat(selectedId);
            if (ok) { showInfo("Kandidat berhasil dihapus!"); loadTable(); clearForm(); }
            else showError("Gagal menghapus kandidat.");
        }
    }

    private void clearForm() {
        selectedId = -1;
        tfName.setText(""); cbPath.setSelectedIndex(0);
        tfWriting.setText(""); tfCoding.setText(""); tfInterview.setText("");
        table.clearSelection();
    }

    private double parseNilai(String text, String field) {
        try { return Double.parseDouble(text.trim()); }
        catch (NumberFormatException e) {
            throw new IllegalArgumentException("Nilai " + field + " harus berupa angka.");
        }
    }

    private void showInfo(String msg)  { JOptionPane.showMessageDialog(this, msg, "Info",  JOptionPane.INFORMATION_MESSAGE); }
    private void showError(String msg) { JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
}