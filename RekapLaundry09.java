import java.util.Scanner;

public class RekapLaundry09 {
    static String[] namaHari = {"senin", "selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};

    public static void inputBeratCucian(Scanner input, String[] layanan, int[][] data) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(" Hari " + namaHari[j] + "(kg): ");
                data[i][j] = input.nextInt();
            }
        }
    }
    public static void tampilkanTabel(String[] layanan, int[] hargaPerKg, int[][] data) {
        System.out.println("\n=== Rekap berat cucian (kg) ===");
        System.out.printf("%-15s %-12s", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf("%-8s", hari);
        }
        System.out.println();
        System.out.println("------------------------------------------------------");

        for (int i = 0; i < layanan.length; i++) {
            System.out.printf("%-15s Rp%-10d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    public static void tampilkanLayananTertinggi(String[] layanan, int[][] data) {
       int idxTerbesar = 0;
       int maxTotal = totalPerLayanan(data, 0);
       
       for (int i = 1; i < layanan.length; i++) {
        int totalSaatIni = totalPerLayanan(data, i);
        if (totalSaatIni > maxTotal) {
            maxTotal = totalSaatIni;
            idxTerbesar = i;
        }
       }
       System.out.println("\n=== Layanan Berat Terbesar ===");
       System.out.println("Layanan : " + layanan[idxTerbesar]);
       System.out.println("Total   : " + maxTotal + " kg");
    }
    public static int hariTersibuk(int[][] data) {
        int jumlahHari = data[0].length;
        int idxHariTerbesar = 0;
        int maxBeratHari = 0;

        for (int i = 0; i < data.length; i++) {
            maxBeratHari += data[i][0];
        }
        for (int j = 1; j < jumlahHari; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari +=data[i][j];
            }
            if (totalHari > maxBeratHari) {
                maxBeratHari = totalHari;
                idxHariTerbesar = j;
            }
        }
        return idxHariTerbesar;
    }
    public static void tampilkanPendapatan(String[] layanan, int[] hargaPerKg, int[][] data) {
        System.out.println("\n=== Pendapatan Laundry ===");
        long totalPendapatan = 0;

        for (int i = 0; i < layanan.length; i++) {
            int totalKg = totalPerLayanan(data, i);
            long pendapatanLayanan = (long) totalKg*hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;
            System.out.printf("%-15s : %3d kg x Rp%-6d = Rp%d&n", 
                layanan[i], totalKg, hargaPerKg[i], pendapatanLayanan);
        }
        System.out.println("------------------------------------------------");
        System.out.println("Total pendapatan 6 hari : Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] layanan = {"Cuci Kering", "Cuci sterika", "Setrika saja", "Express"};
        int[] hargaPerKg = {6000, 8000, 5000, 12000};
        int[][] dataBerat = {
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };
        tampilkanTabel(layanan, hargaPerKg, dataBerat);

        System.out.println("\n=== Total Berat Per Layanan (6 Hari) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(dataBerat, i) + " kg");
        }
        tampilkanLayananTertinggi(layanan, dataBerat);

        int idxHariSibuk = hariTersibuk(dataBerat);
        System.out.println("\n=== Hari Tersibuk ===");
        System.out.println(" Hari tersibuk : " + namaHari[idxHariSibuk] + "(indeks ke-" + idxHariSibuk + ")");

        tampilkanPendapatan(layanan, hargaPerKg, dataBerat);

        sc.close();
    }
}
