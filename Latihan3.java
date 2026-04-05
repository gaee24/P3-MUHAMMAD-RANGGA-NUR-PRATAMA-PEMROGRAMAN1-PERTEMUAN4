import java.util.Scanner;

public class Latihan3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double Makan, Transport, Belanja, Diskon ;
        double total, d_diskon, bayar;


        System.out.print("Masukkan Biaya Makan : ");
        Makan = input.nextDouble();

        System.out.print("Masukkan Biaya Transport : ");
        Transport = input.nextDouble();

        System.out.print("Masukkan Biaya Belanja : ");
        Belanja = input.nextDouble();

        System.out.print("Masukkan Diskon : ");
        Diskon = input.nextDouble();
        


        total = Makan + Transport + Belanja;
        d_diskon = total * Diskon / 100;
        bayar = total - d_diskon;

        System.out.println("\n=================================");
        System.out.println("\nTotal sebelum diskon : " + total);
        System.out.println("Diskon "+Diskon+ "% : " + d_diskon);
        System.out.println("Total setelah diskon : " + bayar);
    }
}