
// File: Buku.java
import java.sql.*;
import java.util.Scanner;

public class Buku {
    private static final Scanner input = new Scanner(System.in);

    // CREATE
    public static void tambahBuku() {
        System.out.print("Kode Buku : ");
        String kode = input.nextLine();
        System.out.print("Judul Buku : ");
        String judul = input.nextLine();
        System.out.print("Penulis : ");
        String penulis = input.nextLine();
        System.out.print("Stok : ");
        int stok = input.nextInt();
        input.nextLine();

        String sql = "INSERT INTO buku (kode_buku, judul_buku, penulis, stok) VALUES (?, ?, ?, ?)";
        try (java.sql.Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            ps.setString(2, judul);
            ps.setString(3, penulis);
            ps.setInt(4, stok);
            ps.executeUpdate();

            System.out.println("Data berhasil ditambahkan!");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // UPDATE (ubah stok berdasarkan kode)
    public static void updateBuku() {
        System.out.print("Masukkan Kode Buku yang ingin diupdate: ");
        String kode = input.nextLine();
        System.out.print("Masukkan Stok Baru: ");
        int stok = input.nextInt();
        input.nextLine();

        String sql = "UPDATE buku SET stok=? WHERE kode_buku=?";
        try (java.sql.Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, stok);
            ps.setString(2, kode);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Data berhasil diperbarui!");
            else
                System.out.println("Kode tidak ditemukan.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // DELETE
    public static void hapusBuku() {
        System.out.print("Masukkan Kode Buku yang ingin dihapus: ");
        String kode = input.nextLine();

        String sql = "DELETE FROM buku WHERE kode_buku=?";
        try (java.sql.Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Data berhasil dihapus!");
            else
                System.out.println("Kode tidak ditemukan.");
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // READ (lihat data buku berdasarkan kode)
    public static void tampilBuku() {
        System.out.print("Masukkan Kode : ");
        String kode = input.nextLine();

        String sql = "SELECT * FROM buku WHERE kode_buku=?";
        try (java.sql.Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("=== KATALOG PERPUSTAKAAN ===");
                    System.out.println("Masukkan Kode: " + rs.getString("kode_buku"));
                    System.out.println("Judul: " + rs.getString("judul_buku"));
                    System.out.println("Penulis: " + rs.getString("penulis"));
                    System.out.println("Stok: " + rs.getInt("stok"));
                } else {
                    System.out.println("Data tidak ditemukan.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}