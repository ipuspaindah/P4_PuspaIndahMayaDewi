package Latihan;

import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double realisasi, kehadiran, tugas, uts, uas;

        System.out.print("Realisasi: ");
        realisasi = input.nextDouble();

        System.out.print("Kehadiran: ");
        kehadiran = input.nextDouble();

        System.out.print("Tugas: ");
        tugas = input.nextDouble();

        System.out.print("UTS: ");
        uts = input.nextDouble();

        System.out.print("UAS: ");
        uas = input.nextDouble();

        double total = (kehadiran / realisasi * 10)
                     + (tugas * 0.2)
                     + (uts * 0.3)
                     + (uas * 0.4);

        System.out.println("Total Nilai: " + total);

        input.close();
    }
}