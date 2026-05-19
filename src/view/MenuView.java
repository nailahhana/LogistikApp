package view;

import javax.swing.*;
import java.awt.*;

public class MenuView extends JFrame {
    private String username;

    public MenuView(String username) {
        this.username = username;
        setTitle("LogistikApp - Menu Utama");
        setSize(350, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        JLabel lblWelcome = new JLabel("Selamat Datang, " + username + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        JLabel lblPilih = new JLabel("Pilih menu kelola data:", SwingConstants.CENTER);

        JButton btnKendaraan = new JButton("Data Kendaraan");
        JButton btnSopir = new JButton("Data Sopir");
        JButton btnLogout = new JButton("Logout");

        Dimension btnSize = new Dimension(150, 30);
        btnKendaraan.setPreferredSize(btnSize);
        btnSopir.setPreferredSize(btnSize);
        btnLogout.setPreferredSize(btnSize);

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);

        g.gridy = 0; add(lblWelcome, g);
        g.gridy = 1; add(lblPilih, g);
        g.gridy = 2; add(btnKendaraan, g);
        g.gridy = 3; add(btnSopir, g);
        g.gridy = 4; add(btnLogout, g);

        btnKendaraan.addActionListener(e -> {
            new KendaraanView(username).setVisible(true);
            dispose();
        });

        btnSopir.addActionListener(e -> {
            new SopirView(username).setVisible(true);
            dispose();
        });

        btnLogout.addActionListener(e -> {
            new LoginView();
            dispose();
        });
    }
}