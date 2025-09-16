package Task2;

import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");
        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        // TODO: Implementasikan operasi berikut:

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        // Implementasi di sini...

        double angka3 = angka1 + angka2;
        System.out.println("Hasilnya penjumlahannya adalah = " + angka3);

        double angka4 = angka1 - angka2;
        System.out.println("Hasilnya pengurangan adalah = " + angka4);

        double angka5 = angka1 * angka2;
        System.out.println("Hasilnya perkalian adalah = " + angka5);

        double angka6 = angka1 / angka2;
        System.out.println("Hasilnya pembagian adalah = " + angka6);

        scanner.close();
    }
}