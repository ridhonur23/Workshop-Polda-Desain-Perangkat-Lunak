import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final PPDBService ppdb = new PPDBService();

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n===== SISTEM PPDB =====");
            System.out.println("1. Daftar Siswa");
            System.out.println("2. Proses Seleksi");
            System.out.println("3. Tampilkan Daftar Siswa");
            System.out.println("4. Cari Siswa berdasarkan NISN");
            System.out.println("5. Statistik Pendaftaran");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = bacaInt();

            switch (pilihan) {
                case 1:
                    daftarSiswa();
                    break;
                case 2:
                    prosesSeleksi();
                    break;
                case 3:
                    tampilkanSemuaSiswa();
                    break;
                case 4:
                    cariSiswa();
                    break;
                case 5:
                    tampilkanStatistik();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan sistem PPDB.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid.");
            }
        } while (pilihan != 0);
    }

    private static void daftarSiswa() {
        System.out.println("\n--- FORM PENDAFTARAN SISWA ---");
        System.out.print("NISN: ");
        String nisn = input.nextLine();

        System.out.print("Nama: ");
        String nama = input.nextLine();

        double jarak = bacaDouble("Jarak rumah ke sekolah (km, minimal 0): ", 0, Double.MAX_VALUE);
        double nilai = bacaDouble("Nilai (0-100): ", 0, 100);
        boolean dokumenLengkap = bacaKonfirmasi("Dokumen lengkap (y/n): ");

        try {
            Siswa siswa = new Siswa(nisn, nama, jarak, nilai, dokumenLengkap);
            if (ppdb.daftarSiswa(siswa)) {
                System.out.println("Pendaftaran berhasil.");
            } else {
                System.out.println("Pendaftaran gagal: NISN sudah terdaftar.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Pendaftaran gagal: " + e.getMessage());
        }
    }

    private static void prosesSeleksi() {
        System.out.println("\n--- PROSES SELEKSI ---");
        System.out.print("Masukkan NISN: ");
        String nisn = input.nextLine();

        System.out.println("Pilih jalur seleksi:");
        System.out.println("1. Zonasi");
        System.out.println("2. Prestasi");
        System.out.println("3. Umum");
        System.out.print("Pilihan: ");
        int pilihan = bacaInt();

        JalurSeleksiFactory factory;
        switch (pilihan) {
            case 1: factory = new ZonasiFactory(); break;
            case 2: factory = new PrestasiFactory(); break;
            case 3: factory = new UmumFactory(); break;
            default:
                System.out.println("Pilihan jalur tidak valid.");
                return;
        }

        try {
            HasilSeleksi hasil = ppdb.prosesSeleksi(nisn, factory);
            System.out.println("Jalur seleksi: " + hasil.getNamaJalur());
            System.out.println("Hasil: " + hasil.getStatus());
            System.out.println("Keterangan: " + hasil.getAlasan());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void cariSiswa() {
        System.out.print("\nMasukkan NISN yang dicari: ");
        String nisn = input.nextLine();

        Siswa siswa = ppdb.cariSiswa(nisn);
        if (siswa != null) {
            System.out.println(siswa);
        } else {
            System.out.println("Siswa tidak ditemukan.");
        }
    }

    private static void tampilkanSemuaSiswa() {
        System.out.println("\n--- DAFTAR SISWA ---");
        if (ppdb.getDaftarSiswa().isEmpty()) {
            System.out.println("Belum ada siswa yang terdaftar.");
            return;
        }
        for (Siswa siswa : ppdb.getDaftarSiswa()) {
            System.out.println(siswa);
        }
    }

    private static void tampilkanStatistik() {
        Map<StatusPendaftaran, Integer> statistik = ppdb.hitungStatistik();
        System.out.println("\n--- STATISTIK PPDB ---");
        System.out.println("Total pendaftar        : " + ppdb.getJumlahPendaftar());
        System.out.println("Belum diseleksi        : " + statistik.get(StatusPendaftaran.BELUM_DISELEKSI));
        System.out.println("Lulus                  : " + statistik.get(StatusPendaftaran.LULUS));
        System.out.println("Tidak lulus            : " + statistik.get(StatusPendaftaran.TIDAK_LULUS));
    }

    private static int bacaInt() {
        while (true) {
            try {
                int nilai = Integer.parseInt(input.nextLine());
                return nilai;
            } catch (NumberFormatException e) {
                System.out.print("Masukkan angka yang valid: ");
            }
        }
    }

    private static double bacaDouble(String prompt, double minimal, double maksimal) {
        while (true) {
            System.out.print(prompt);
            try {
                double nilai = Double.parseDouble(input.nextLine().trim().replace(",", "."));
                if (Double.isNaN(nilai) || Double.isInfinite(nilai)
                        || nilai < minimal || nilai > maksimal) {
                    System.out.println("Masukkan angka antara " + minimal + " dan " + maksimal + ".");
                    continue;
                }
                return nilai;
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid.");
            }
        }
    }

    private static boolean bacaKonfirmasi(String prompt) {
        while (true) {
            System.out.print(prompt);
            String jawaban = input.nextLine().trim();
            if (jawaban.equalsIgnoreCase("y") || jawaban.equalsIgnoreCase("ya")) {
                return true;
            }
            if (jawaban.equalsIgnoreCase("n") || jawaban.equalsIgnoreCase("tidak")) {
                return false;
            }
            System.out.println("Jawab dengan y/ya atau n/tidak.");
        }
    }
}
