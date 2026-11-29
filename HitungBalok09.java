import java.util.Scanner;

public class HitungBalok09 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b)* tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasAlasAtap = hitungLuas(p, l);
        int luasDepanBelakang = hitungLuas(p, t);
        int luasSamping = hitungLuas(l, t);
        return 2 * (luasAlasAtap + luasDepanBelakang + luasSamping);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <=3; i++) {
            System.out.println("Balok ke-" + i);

        System.out.print("Masukkan panjang ");
        int p = input.nextInt();

        System.out.print("Masukkan lebar ");
        int l = input.nextInt();

        System.out.print("Masukkan tinggi ");
        int t = input.nextInt();

        int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
        int volume = hitungVolume(t, p, l);

        System.out.println("Luas Permukaan balok ke- " + i + " adalah " + luasPermukaan);
        System.out.println("Volume balok ke- " + i + " adalah " + volume);
        }
      input.close();
    }
}
