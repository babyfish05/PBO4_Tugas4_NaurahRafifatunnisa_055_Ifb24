package PBO_PRAKTIKUM_IFB24_Tugas4;

import java.util.Scanner;

public class Gaji {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIK: ");
        String nik = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Kode Golongan (1-4): ");
        int golongan = input.nextInt();

        int anak = 0;
        double gajiPokok = 0;
        String status = "";

        switch (golongan) {
            case 1:
                gajiPokok = 1200000;
                status = "Menikah";
                break;
            case 2:
                gajiPokok = 1500000;
                status = "Belum Menikah";
                break;
            case 3:
                gajiPokok = 1750000;
                status = "Cerai";
                break;
            case 4:
                gajiPokok = 2000000;
                status = "Menikah dan Punya Anak";
                System.out.print("Masukkan Jumlah Anak: ");
                anak = input.nextInt();
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                return;
        }

        // Hitung tunjangan
        double tunjanganPasangan = 0;
        double tunjanganAnak = 0;

        if (golongan == 1 || golongan == 4) { // hanya menikah atau menikah & punya anak
            tunjanganPasangan = 0.10 * gajiPokok; // 10% dari gaji pokok
        }

        if (golongan == 4) { // punya anak
            tunjanganAnak = 0.05 * gajiPokok * anak; // 5% per anak
        }

        double gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;

        // Output
        System.out.println("\n=== Data Gaji Karyawan ===");
        System.out.println("NIK             : " + nik);
        System.out.println("Nama            : " + nama);
        System.out.println("Golongan        : " + golongan);
        System.out.println("Status          : " + status);
        System.out.println("Gaji Pokok      : Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan : Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak     : Rp" + tunjanganAnak);
        System.out.println("------------------------------");
        System.out.println("Gaji Bersih     : Rp" + gajiBersih);
    }
}
