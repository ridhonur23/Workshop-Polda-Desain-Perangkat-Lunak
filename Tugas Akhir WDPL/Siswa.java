public class Siswa {
    private final String nisn;
    private final String nama;
    private final double jarak;
    private final double nilai;
    private final boolean dokumenLengkap;
    private StatusPendaftaran status;

    public Siswa(String nisn, String nama, double jarak, double nilai, boolean dokumenLengkap) {
        this.nisn = wajibDiisi(nisn, "NISN");
        this.nama = wajibDiisi(nama, "Nama");
        if (Double.isNaN(jarak) || Double.isInfinite(jarak) || jarak < 0) {
            throw new IllegalArgumentException("Jarak harus berupa angka nol atau lebih.");
        }
        if (Double.isNaN(nilai) || Double.isInfinite(nilai) || nilai < 0 || nilai > 100) {
            throw new IllegalArgumentException("Nilai harus berada di antara 0 dan 100.");
        }
        this.jarak = jarak;
        this.nilai = nilai;
        this.dokumenLengkap = dokumenLengkap;
        this.status = StatusPendaftaran.BELUM_DISELEKSI;
    }

    private static String wajibDiisi(String nilai, String namaField) {
        if (nilai == null || nilai.trim().isEmpty()) {
            throw new IllegalArgumentException(namaField + " tidak boleh kosong.");
        }
        return nilai.trim();
    }

    public String getNisn() { return nisn; }
    public String getNama() { return nama; }
    public double getJarak() { return jarak; }
    public double getNilai() { return nilai; }
    public boolean isDokumenLengkap() { return dokumenLengkap; }
    public StatusPendaftaran getStatus() { return status; }
    public void setStatus(StatusPendaftaran status) {
        if (status == null) {
            throw new IllegalArgumentException("Status pendaftaran tidak boleh null.");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return "NISN: " + nisn
                + " | Nama: " + nama
                + " | Jarak: " + jarak + " km"
                + " | Nilai: " + nilai
                + " | Dokumen: " + (dokumenLengkap ? "Lengkap" : "Tidak lengkap")
                + " | Status: " + status;
    }
}
