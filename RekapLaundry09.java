import java.util.Scanner;

public class RekapLaundry09 {
    public static void inputInfoLayanan(Scanner sc, String[] layanan, int[] hargaPerKg) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nData layanan ke- " + (i+1) + ": ");
            System.out.print(" Nama layanan: ");
            layanan[i] = sc.nextLine();
            System.out.print(" Hrga per kg: ");
            hargaPerKg[i] = sc.nextInt();
            sc.nextLine();
        }
    }
    public static void inputBeratCucian(Scanner sc, String[] layanan, int[][] data) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\nInput berat cucian untuk layanan: " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print(" Hari ke-" + (j+1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    public static void tampilkanTabel(String[][] layanan, int hargaPerKg, int[][] data) {
        int jumlahHari = data[0].length;
        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        System.out.printf("%-18s %-12s", "layanan", "Harga/kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%-11s", "Hari ke-" + (j+1));;
        }
        System.out.println();
    }
}
    public static int totalPerLayanan(int[][] data, int idxLyanan) {
       int total = 0;
       for (int j = 0; j < data[idxLyanan].length; j++) {
        total += data[idxLyanan][j];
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
        int jumlahHari = data[0].length;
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
        System.out.println("Total pendapatan (" + jumlahHari + " hari) : Rp" + totalPendapatan);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] hargaPerKg = new int[jumlahLayanan];
        int[][] dataBerat = new int[jumlahLayanan][jumlahHari];

        inputInfoLayanan(sc, layanan, hargaPerKg);
        inputBeratCucian(sc, layanan, dataBerat);
        tampilkanTabel(layanan, hargaPerKg, dataBerat);

        System.out.println("\n=== Total Berat Per Layanan (6 Hari) ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(dataBerat, i) + " kg");
        }
        tampilkanLayananTertinggi(layanan, dataBerat);

        int idxHariSibuk = hariTersibuk(dataBerat);
        System.out.println("\n=== Hari Tersibuk ===");
        System.out.println(" Hari tersibuk : Hari ke-" + (idxHariSibuk + 1) + "(indeks ke-" + idxHariSibuk + ")");

        tampilkanPendapatan(layanan, hargaPerKg, dataBerat);

        sc.close();
    }
}
