package PBO_PRAKTIKUM_IFB24_Tugas4;
import java.util.Scanner;
public class Kasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah memiliki kartu member? (ya/tidak): ");
        String member = input.next().toLowerCase();

        System.out.print("Masukkan total belanja: Rp");
        double totalBelanja = input.nextDouble();

        double diskon = 0;

        if (member.equals("ya")) {
            if (totalBelanja > 500000) {
                diskon = 50000;
            } else if (totalBelanja > 100000) {
                diskon = 15000;
            }
        } else {
            if (totalBelanja > 100000) {
                diskon = 10000;
            }
        }

        double totalBayar = totalBelanja - diskon;

        System.out.println("\nTotal belanja: Rp" + totalBelanja);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Total bayar: Rp" + totalBayar);

        System.out.print("Masukkan uang yang dibayarkan: Rp");
        double uangDibayar = input.nextDouble();

        double kembalian = uangDibayar - totalBayar;

        System.out.println("Kembalian: Rp" + kembalian);
    }
}