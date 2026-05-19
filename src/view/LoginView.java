package view;

import controller.LoginController;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private LoginController controller = new LoginController();

    public LoginView() {
        setTitle("LogistikApp - Login");
        setSize(350, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridBagLayout());

        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8, 10, 8, 10);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Login Sistem", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        add(title, g);

        g.gridwidth = 1;
        g.gridy = 1; g.gridx = 0; add(new JLabel("Username:"), g);
        txtUsername = new JTextField(15);
        g.gridx = 1; add(txtUsername, g);

        g.gridy = 2; g.gridx = 0; add(new JLabel("Password:"), g);
        txtPassword = new JPasswordField(15);
        g.gridx = 1; add(txtPassword, g);

        JButton btnLogin = new JButton("Login");
        g.gridy = 3; g.gridx = 0; g.gridwidth = 2;
        add(btnLogin, g);

        // Aksi tombol Login
        btnLogin.addActionListener(e -> {
            String user = txtUsername.getText().trim();
            String pass = new String(txtPassword.getPassword());

            // Validasi field kosong
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username dan password tidak boleh kosong!");
                return;
            }

            // Cek ke database via controller
            String result = controller.login(user, pass);
            if (result != null) {
                new MenuView(result).setVisible(true);
                dispose(); // tutup jendela login
            } else {
                JOptionPane.showMessageDialog(this, "Username atau password salah!");
            }
        });

        setVisible(true);
    }
}