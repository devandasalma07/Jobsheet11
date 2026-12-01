import java.util.Scanner;

public class Banksampah09 {
    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i+1) + "(kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }
    static void tampilanSetotan(double[] setoran) {
        System.out.println("\n--- Daftar berat setoran Nasabah ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d (indeks %d): %.2f kg\n", (i+1), i, setoran[i]);
        }
    }
    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }
    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat*hargaPerKg;
    }
    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbesar = 0;
        for(int i = 1; i < setoran.length; i++) {
            idxTerbesar = i;
            }
        return idxTerbesar;
    }
    public static void main(String[] args) {
        final double Harga_Per_Kg = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            sc.close();
            return;
        }
        double[] dataSetoran = inputSetoran(n);
        tampilanSetotan(dataSetoran);
        double totalBerat = totalSetoran(dataSetoran);
        System.out.printf("\nTotal berat setoran seluruh nasabah: %.2f kg\n", totalBerat);

        System.out.println("\n--- saldo nasabah (Rp3.000/kg) ---");
        double totalSaldo = 0;
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], Harga_Per_Kg);
            totalSaldo += saldo;
            System.out.printf("Saldo nasabah ke-%d: Rp%.2f\n", (i+1), saldo);
    }
    System.out.printf("Total saldo seluruh nasabah: Rp%.2f\n", totalSaldo);

    int idxMax = nasabahTerbanyak(dataSetoran);
    System.out.printf("\nSetoran terbesar dimiliki oleh nasabah ke-%d (indeks %d) dengan berat %.2f kg.\n",
    (idxMax + 1), idxMax, dataSetoran[idxMax]);

    sc.close();
  }  
}
