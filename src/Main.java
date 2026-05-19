import database.DBConnection;
import view.LoginView;

public class Main {
    public static void main(String[] args) {
        try {
            DBConnection.getConnection();
            System.out.println("Koneksi berhasil!");
        } catch (Exception e) {
            System.out.println("Koneksi GAGAL: " + e.getMessage());
        }
        javax.swing.SwingUtilities.invokeLater(() -> new LoginView());
    }
}

