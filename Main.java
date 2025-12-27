
// File: Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\n=== MENU PERPUSTAKAAN ===");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampilkan Data Buku");
            System.out.println("3. Update Stok Buku");
            System.out.println("4. Hapus Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih Menu: ");
            pilihan = scan.nextInt();
            scan.nextLine();

            switch (pilihan) {
                case 1 -> Buku.tambahBuku();
                case 2 -> Buku.tampilBuku();
                case 3 -> Buku.updateBuku();
                case 4 -> Buku.hapusBuku();
                case 5 -> System.out.println("Keluar...");
                default -> System.out.println("Pilihan tidak valid");
            }
        } while (pilihan != 5);
        scan.close();
    }
}