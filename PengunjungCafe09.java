public class PengunjungCafe09 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama: namaPengunjung) {
            System.out.println("- " + nama);
    }
}
    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }
public static void main(String[] args) {    
    daftarPengunjung("Ali", "Budi", "Citra");

    System.out.println("Total (1 argumen): " + hitungTotalBelanja(15000));
    System.out.println("Total (3 argumen): " + hitungTotalBelanja(12000, 18000, 10000));
    System.out.println("Total (5 argumen): " + hitungTotalBelanja(20000, 15000, 8000, 12000, 5000));
    }  
}
