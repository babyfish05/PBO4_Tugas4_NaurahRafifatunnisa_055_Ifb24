package PBO_PRAKTIKUM_IFB24_Tugas4;
import java.util.Scanner;
public class Kabisat {
      public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Tahun (1909 - 2024) : ");
        int tahun = input.nextInt();
        if (tahun % 400 == 0 || (tahun % 4 == 0 && tahun % 100 != 0)) {
            System.out.println(tahun + " adalah tahun kabisat");
        } else {
            System.out.println(tahun + " bukan tahun kabisat");
        }

       
    }
}
