package view;

import controller.SopirController;
import model.Sopir;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SopirView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private SopirController controller = new SopirController();
    private JTextField txtCari;
    private String username;
    private List<Integer> idList = new ArrayList<>();

    public SopirView(String username) {
        this.username = username;
        setTitle("Kelola Data Sopir");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new BorderLayout());
        JLabel lbl = new JLabel("  Tabel Data Sopir");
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

        tableModel = new DefaultTableModel(new String[]{"No", "Nama Sopir", "No SIM", "No HP"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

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

        btnCari.addActionListener(e -> loadData(controller.search(txtCari.getText().trim())));

        txtCari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { loadData(controller.search(txtCari.getText().trim())); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { loadData(controller.search(txtCari.getText().trim())); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
        });

        btnTambah.addActionListener(e -> {
            String nama = JOptionPane.showInputDialog(this, "Nama Sopir:");
            if (nama == null || nama.trim().isEmpty()) return;
            String sim = JOptionPane.showInputDialog(this, "No SIM:");
            if (sim == null || sim.trim().isEmpty()) return;
            String hp = JOptionPane.showInputDialog(this, "No HP:");
            if (hp == null || hp.trim().isEmpty()) return;
            controller.tambah(nama, sim, hp);
            loadData(controller.getAll());
        });

        btnEdit.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return; }
            int id = idList.get(row);
            String nama = JOptionPane.showInputDialog(this, "Nama:", tableModel.getValueAt(row, 1));
            if (nama == null || nama.trim().isEmpty()) return;
            String sim = JOptionPane.showInputDialog(this, "No SIM:", tableModel.getValueAt(row, 2));
            if (sim == null || sim.trim().isEmpty()) return;
            String hp = JOptionPane.showInputDialog(this, "No HP:", tableModel.getValueAt(row, 3));
            if (hp == null || hp.trim().isEmpty()) return;
            controller.edit(id, nama, sim, hp);
            loadData(controller.getAll());
        });

        btnHapus.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data dulu!"); return; }
            int id = idList.get(row);
            int confirm = JOptionPane.showConfirmDialog(this, "Yakin ingin menghapus?");
            if (confirm == JOptionPane.YES_OPTION) {
                controller.hapus(id);
                loadData(controller.getAll());
            }
        });

        btnBack.addActionListener(e -> {
            new MenuView(username).setVisible(true);
            dispose();
        });
    }

    private void loadData(List<Sopir> list) {
        tableModel.setRowCount(0);
        idList.clear();
        int nomor = 1;
        for (Sopir s : list) {
            tableModel.addRow(new Object[]{nomor++, s.getNama(), s.getNoSim(), s.getNoHp()});
            idList.add(s.getId());
        }
    }
}