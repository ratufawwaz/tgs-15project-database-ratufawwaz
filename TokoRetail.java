import java.sql.*;
import java.util.Scanner;

public class TokoRetail {

    static final String URL = "jdbc:mysql://localhost:3306/toko_retail";
    static final String USER = "root";
    static final String PASS = "";

    public static void tampilData() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASS);

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM barang");

            System.out.println("\nDAFTAR BARANG");
            System.out.println("------------------------------------------------");
            System.out.printf("%-10s %-20s %-10s %-10s\n",
                    "Kode", "Nama Barang", "Harga", "Stok");
            System.out.println("------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-10s %-20s %-10d %-10d\n",
                        rs.getString("kode"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga"),
                        rs.getInt("stok"));
            }

            conn.close();

        } catch (Exception e) {
            System.out.println("Error : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int pilihan;

        do {

            System.out.println("\n=====================");
            System.out.println("MENU TOKO RETAIL");
            System.out.println("=====================");
            System.out.println("1. Tampil Semua Data");
            System.out.println("2. Tambah Data");
            System.out.println("3. Cari Data");
            System.out.println("4. Ubah Data");
            System.out.println("5. Hapus Data");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");

            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    tampilData();

                    // 📸 SS MENU 1
                    break;

                case 2:
                    try {

                        input.nextLine();

                        System.out.print("Kode Barang : ");
                        String kode = input.nextLine();

                        System.out.print("Nama Barang : ");
                        String nama = input.nextLine();

                        System.out.print("Harga : ");
                        int harga = input.nextInt();

                        System.out.print("Stok : ");
                        int stok = input.nextInt();

                        Connection conn = DriverManager.getConnection(URL, USER, PASS);

                        String sql = "INSERT INTO barang VALUES (?,?,?,?)";

                        PreparedStatement ps = conn.prepareStatement(sql);

                        ps.setString(1, kode);
                        ps.setString(2, nama);
                        ps.setInt(3, harga);
                        ps.setInt(4, stok);

                        ps.executeUpdate();

                        System.out.println("Data berhasil ditambahkan");

                        // 📸 SS MENU 2

                        conn.close();

                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;

                case 3:
                    try {

                        input.nextLine();

                        System.out.print("Masukkan Kode Barang : ");
                        String kodeCari = input.nextLine();

                        Connection conn = DriverManager.getConnection(URL, USER, PASS);

                        String sql = "SELECT * FROM barang WHERE kode=?";

                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, kodeCari);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()) {

                            System.out.println("\nData Ditemukan");
                            System.out.println("Kode  : " + rs.getString("kode"));
                            System.out.println("Nama  : " + rs.getString("nama_barang"));
                            System.out.println("Harga : " + rs.getInt("harga"));
                            System.out.println("Stok  : " + rs.getInt("stok"));

                            // 📸 SS MENU 3

                        } else {
                            System.out.println("Data tidak ditemukan");
                        }

                        conn.close();

                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;

                case 4:
                    try {

                        input.nextLine();

                        System.out.print("Kode Barang : ");
                        String kodeUbah = input.nextLine();

                        System.out.print("Harga Baru : ");
                        int hargaBaru = input.nextInt();

                        Connection conn = DriverManager.getConnection(URL, USER, PASS);

                        String sql = "UPDATE barang SET harga=? WHERE kode=?";

                        PreparedStatement ps = conn.prepareStatement(sql);

                        ps.setInt(1, hargaBaru);
                        ps.setString(2, kodeUbah);

                        int hasil = ps.executeUpdate();

                        if (hasil > 0) {
                            System.out.println("Data berhasil diubah");

                            // 📸 SS MENU 4
                        } else {
                            System.out.println("Data tidak ditemukan");
                        }

                        conn.close();

                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;

                case 5:
                    try {

                        input.nextLine();

                        System.out.print("Kode Barang : ");
                        String kodeHapus = input.nextLine();

                        Connection conn = DriverManager.getConnection(URL, USER, PASS);

                        String sql = "DELETE FROM barang WHERE kode=?";

                        PreparedStatement ps = conn.prepareStatement(sql);

                        ps.setString(1, kodeHapus);

                        int hasil = ps.executeUpdate();

                        if (hasil > 0) {
                            System.out.println("Data berhasil dihapus");

                            // 📸 SS MENU 5
                        } else {
                            System.out.println("Data tidak ditemukan");
                        }

                        conn.close();

                    } catch (Exception e) {
                        System.out.println("Error : " + e.getMessage());
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih");

                    // 📸 SS MENU KELUAR
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia");
            }

        } while (pilihan != 0);

        input.close();
    }
}