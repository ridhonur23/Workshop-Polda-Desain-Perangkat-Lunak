public class HasilSeleksi {
    private final String namaJalur;
    private final StatusPendaftaran status;
    private final String alasan;

    public HasilSeleksi(String namaJalur, boolean lolos, String alasan) {
        if (namaJalur == null || namaJalur.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama jalur tidak boleh kosong.");
        }
        if (alasan == null || alasan.trim().isEmpty()) {
            throw new IllegalArgumentException("Alasan hasil seleksi tidak boleh kosong.");
        }
        this.namaJalur = namaJalur.trim();
        this.status = lolos ? StatusPendaftaran.LULUS : StatusPendaftaran.TIDAK_LULUS;
        this.alasan = alasan.trim();
    }

    public String getNamaJalur() {
        return namaJalur;
    }

    public StatusPendaftaran getStatus() {
        return status;
    }

    public String getAlasan() {
        return alasan;
    }
}
