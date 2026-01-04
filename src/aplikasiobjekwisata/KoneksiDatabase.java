package aplikasiobjekwisata;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class KoneksiDatabase {
    // Variabel statis untuk menyimpan koneksi
    private static Connection koneksi;

    // Method untuk mendapatkan koneksi
    public static Connection getKoneksi() {
        // Periksa apakah koneksi belum dibuat
        if (koneksi == null) {
            try {
                // 1. Definisikan URL, User, dan Password database
                String url = "jdbc:mysql://localhost:3306/db_wisata"; // Ganti port jika perlu
                String user = "root"; // Username MySQL Anda
                String pass = ""; // Password MySQL Anda (kosong jika tidak ada)
                
                // 2. Registrasi Driver
                // NOTE: Untuk MySQL Connector/J versi 8.0 ke atas, baris ini mungkin tidak diperlukan
                // Class.forName("com.mysql.cj.jdbc.Driver"); 

                // 3. Buat koneksi
                koneksi = DriverManager.getConnection(url, user, pass);
                // JOptionPane.showMessageDialog(null, "Koneksi Berhasil!", "Success", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (SQLException e) {
                // Tampilkan pesan error jika koneksi gagal
                JOptionPane.showMessageDialog(null, "Koneksi Gagal: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                System.err.println("Koneksi Error: " + e.getMessage());
            }
        }
        return koneksi;
    }
    
    // Method main untuk uji coba koneksi (opsional)
    public static void main(String[] args) {
        Connection conn = KoneksiDatabase.getKoneksi();
        if (conn != null) {
            System.out.println("Koneksi berhasil!");
        } else {
            System.out.println("Koneksi gagal.");
        }
    }
}