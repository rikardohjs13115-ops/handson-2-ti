package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);


        System.out.println("3. Mata uang rupiah ke dolar:");
        double rupiah = 16415.30;
        double rata2 = 16000.0;
        double dollar = rupiah / rata2;

        System.out.println("Nilai awal (Rupiah): " + rupiah);
        System.out.println("Nilai setelah dikonversi (dollar): " + dollar);
        System.out.println("Data lost karena pembulatan : " + (dollar - Math.floor(dollar)));

        double gps = 843.69588712;
        double gps1 = Math.floor(gps);

        System.out.println("jarak GPS Sebenarnya: " + gps);
        System.out.println("jarak setelah konversi: " + gps1);
        System.out.println("data loss: " + (gps - gps1));

        double Milidetik = 7890.323;
        int detik = (int) (Milidetik / 1000);
        double sisaMilidetik = Milidetik % 1000;

        System.out.println("Waktu Awal (Milidetik): " + Milidetik);
        System.out.println("Waktu setelah dikonversi (detik): " + detik);
        System.out.println("data loss: " + sisaMilidetik);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // 3. Konversi mata uang (rupiah ke dollar dengan presisi)
        //4. Pengukuran jarak GPS
        //5. Perhitungan waktu dengan milidetik
    }
}