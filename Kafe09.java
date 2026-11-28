import java.util.Scanner;

public class Kafe09 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    boolean isMember = true;
    Menu("Andi", isMember);

    int totalKeseluruhan = 0;
    String lanjut;

    do {
        System.out.println("\nMasukkan nomor menu yang ingin anda pesan: ");
        int pilihanMenu = sc.nextInt();

        if (pilihanMenu < 1 || pilihanMenu > 6) {
            System.out.println("Menu tidak tersedia");
        } else {
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            totalKeseluruhan += hitungTotalHarga09(pilihanMenu, banyakItem);
        }
        System.out.print("Apakah ingin memesan menu yang lain? (y/n): ");
        lanjut = sc.next();
    } while (lanjut.equalsIgnoreCase("y"));

    System.out.print("Masukkan kode promo (jika ada): ");
    String kodePromo = sc.next();

    int besarDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
    int totalBayar = totalKeseluruhan - besarDiskon;

    System.err.println("Total harga pesanan : Rp " + totalKeseluruhan);
    System.out.println("Besar diskon        : Rp " + besarDiskon);
    System.out.println("Total yang dibayar  : Rp " + totalBayar);

    sc.close();
}
public static void Menu(String namaPelanggan, boolean isMember) {
    System.out.println("Selamat datang, " + namaPelanggan + "!");

    if (isMember) {
        System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
    }
    System.out.println("===== MENU RESTO KAFE =====");
    System.out.println("1. Kopi Hitam - Rp 15,000");
    System.out.println("2. Cappucino - Rp 20,000");
    System.out.println("3. Latte - Rp 22,000");
    System.out.println("4. Teh Tarik - Rp 12,000");
    System.out.println("5. Roti Bakar - Rp 10,000");
    System.out.println("6. Mie Goreng - Rp 18,000");
    System.out.println("=========================");
    System.out.println("Silahkan pilih menu yang anda inginkan. ");
    }
    public static int hitungTotalHarga09(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equals("DISKON50")) {
            persenDiskon += 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon += 30;
        } else {
            System.out.println("Kode promo invalid");
        }
        if (isMember) {
            persenDiskon += 10;
        }
        int nominalDiskon = (total*persenDiskon) / 100;
        return nominalDiskon;
    }
}
    



