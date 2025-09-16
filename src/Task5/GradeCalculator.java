package Task5;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM PERHITUNGAN NILAI ===");

        // Input data mahasiswa
        System.out.print("Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Mata Kuliah: ");
        String mataKuliah = scanner.nextLine();

        // Input komponen nilai
        System.out.print("Nilai Tugas (0-100): ");
        double nilaiTugas = scanner.nextDouble();

        System.out.print("Nilai UTS (0-100): ");
        double nilaiUTS = scanner.nextDouble();

        System.out.print("Nilai UAS (0-100): ");
        double nilaiUAS = scanner.nextDouble();

        // - Validasi input (nilai harus 0-100)
        do {
            System.out.println("Nilai tugas (0-100)");
            nilaiTugas = scanner.nextDouble();
        } while (nilaiTugas < 0 || nilaiTugas > 100);

        do {
            System.out.println("Nilai UTS (0-100)");
            nilaiUTS = scanner.nextDouble();
        } while (nilaiUTS < 0 || nilaiUTS > 100);

        do {
            System.out.println("Nilai UAS (0-100)");
            nilaiUAS = scanner.nextDouble();
        } while (nilaiUAS < 0 || nilaiUAS > 100);


        // Hitung nilai akhir (bobot: Tugas 30%, UTS 30%, UAS 40%)
        double nilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);

        // Tentukan grade huruf
        char gradeHuruf;
        String keterangan;

        if (nilaiAkhir >= 85) {
            gradeHuruf = 'A';
            keterangan = "Sangat Baik";
        } else if (nilaiAkhir >= 70) {
            gradeHuruf = 'B';
            keterangan = "Baik";
        } else if (nilaiAkhir >= 60) {
            gradeHuruf = 'C';
            keterangan = "Cukup";
        } else if (nilaiAkhir >= 50) {
            gradeHuruf = 'D';
            keterangan = "Kurang";
        } else {
            gradeHuruf = 'E';
            keterangan = "Gagal";
        }

        //konversi nilai ke skala 4.0
        double skala4;
        if (nilaiAkhir >= 85) {
            skala4 = 4.0;
        } else if (nilaiAkhir >= 70) {
            skala4 = 3.0;
        } else if (nilaiAkhir >= 60) {
            skala4 = 2.0;
        } else if (nilaiAkhir >= 50) {
            skala4 = 1.0;
        } else {
            skala4 = 0.0;
        }

        //Status Kelulusan
        String StatusKelulusan = (nilaiAkhir >= 60) ? "Lulus" : "Tidak Lulus";

        // Output hasil
        System.out.println("=== HASIL PERHITUNGAN NILAI ===");
        System.out.println("Mahasiswa     : " + nama);
        System.out.println("Mata Kuliah   : " + mataKuliah);
        System.out.println("Nilai Tugas   : " + nilaiTugas);
        System.out.println("Nilai UTS     : " + nilaiUTS);
        System.out.println("Nilai UAS     : " + nilaiUAS);
        System.out.println("Nilai Akhir   : " + String.format("%.2f", nilaiAkhir));
        System.out.println("Grade         : " + gradeHuruf);
        System.out.println("Keterangan    : " + keterangan);


        scanner.close();
    }
}