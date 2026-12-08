public class SeleksiPrestasi implements JalurSeleksi {
    private static final double NILAI_MINIMAL = 85.0;

    @Override
    public HasilSeleksi evaluasi(Siswa siswa) {
        if (siswa == null) {
            throw new IllegalArgumentException("Data siswa tidak boleh null.");
        }
        if (!siswa.isDokumenLengkap()) {
            return new HasilSeleksi(getNamaJalur(), false, "Dokumen persyaratan belum lengkap.");
        }
        if (siswa.getNilai() < NILAI_MINIMAL) {
            return new HasilSeleksi(
                    getNamaJalur(),
                    false,
                    String.format("Nilai %.2f belum mencapai nilai minimal %.2f.", siswa.getNilai(), NILAI_MINIMAL));
        }
        return new HasilSeleksi(
                getNamaJalur(),
                true,
                String.format("Dokumen lengkap dan nilai %.2f memenuhi batas minimal %.2f.",
                        siswa.getNilai(), NILAI_MINIMAL));
    }

    @Override
    public String getNamaJalur() {
        return "PRESTASI";
    }
}
