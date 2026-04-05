import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double makan, transport, belanja, total;

        System.out.print("Masukkan pengeluaran makan: ");
        makan = input.nextDouble();

        System.out.print("Masukkan pengeluaran transport: ");
        transport = input.nextDouble();

        System.out.print("Masukkan pengeluaran belanja: ");
        belanja = input.nextDouble();

        total = makan + transport + belanja;

        System.out.println("\n====== Persentase ======");
        System.out.println("Makan : " + (makan / total * 100) + "%");
        System.out.println("Transport : " + (transport / total * 100) + "%");
        System.out.println("Belanja : " + (belanja / total * 100) + "%");
    }
}