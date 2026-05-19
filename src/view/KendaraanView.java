package view;

import controller.KendaraanController;
import model.Kendaraan;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class KendaraanView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private KendaraanController controller = new KendaraanController();
    private JTextField txtCari;
    private String username;
    private List<Integer> idList = new ArrayList<>();

    public KendaraanView(String username) {
        this.username = username;
        setTitle("Kelola Data Kendaraan");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Panel atas
        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel lbl = new JLabel("  Tabel Data Kendaraan");
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        topPanel.add(lbl, BorderLayout.WEST);

        JPanel cariPanel = new JPanel();
        txtCari = new JTextField(15);
        JButton btnCari = new JButton("Cari Data");
        cariPanel.add(new JLabel("Cari:"));
        cariPanel.add(txtCari);
        cariPanel.add(btnCari);
        topPanel.add(cariPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // Tabel
        tableModel = new DefaultTableModel(new String[]{"No", "Plat Nomor", "Jenis", "Merk"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Panel bawah
        JPanel botPanel = new JPanel();
        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBack = new JButton("Kembali ke Menu");
        botPanel.add(btnTambah);
        botPanel.add(btnEdit);
        botPanel.add(btnHapus);
        botPanel.add(btnBack);
        add(botPanel, BorderLayout.SOUTH);

        loadData(controller.getAll());

        // Cari pakai tombol
        btnCari.addActionListener(e -> loadData(controller.search(txtCari.getText().trim())));

        // Cari real-time saat mengetik
        txtCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadData(controller.search(txtCari.getText().trim())); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadData(controller.search(txtCari.getText().trim())); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
        });

        // Tambah
        btnTambah.addActionListener(e -> {
            String plat = JOptionPane.showInputDialog(this, "Plat Nomor:");
            if (plat == null || plat.trim().isEmpty()) return;
            String[] pilihanJenis = {"Truk", "Pickup", "Van"};
            String jenis = (String) JOptionPane.showInputDialog(this, "Pilih Jenis:",
                "Jenis Kendaraan", JOptionPane.QUESTION_MESSAGE, null, pilihanJenis, pilihanJenis[0]);
            if (jenis == null) return;
            String merk = JOptionPane.showInputDialog(this, "Merk:");
            if (merk == null || merk.trim().isEmpty()) return;
            controller.tambah(plat, jenis, merk);
            loadData(controller.getAll());
        });

        // Edit
        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return; }
            int id = idList.get(row);
            String plat = JOptionPane.showInputDialog(this, "Plat Nomor:", tableModel.getValueAt(row, 1));
            if (plat == null || plat.trim().isEmpty()) return;
            String[] pilihanJenis = {"Truk", "Pickup", "Van"};
            String jenis = (String) JOptionPane.showInputDialog(this, "Pilih Jenis:",
                "Jenis Kendaraan", JOptionPane.QUESTION_MESSAGE, null, pilihanJenis, tableModel.getValueAt(row, 2));
            if (jenis == null) return;
            String merk = JOptionPane.showInputDialog(this, "Merk:", tableModel.getValueAt(row, 3));
            if (merk == null || merk.trim().isEmpty()) return;
            controller.edit(id, plat, jenis, merk);
            loadData(controller.getAll());
        });

        // Hapus
        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return; }
            int id = idList.get(row);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus data ini?");
            if (confirm == JOptionPane.YES_OPTION) {
                controller.hapus(id);
                loadData(controller.getAll());
            }
        });

        // Kembali
        btnBack.addActionListener(e -> {
            new MenuView(username).setVisible(true);
            dispose();
        });
    }

    private void loadData(List<Kendaraan> list) {
        tableModel.setRowCount(0);
        idList.clear();
        int nomor = 1;
        for (Kendaraan k : list) {
            tableModel.addRow(new Object[]{nomor++, k.getPlatNomor(), k.getJenis(), k.getMerk()});
            idList.add(k.getId());
        }
    }
}