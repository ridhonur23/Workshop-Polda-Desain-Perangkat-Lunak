public class SeleksiZonasi implements JalurSeleksi {
    private static final double JARAK_MAKSIMAL = 3.0;

    @Override
    public HasilSeleksi evaluasi(Siswa siswa) {
        if (siswa == null) {
            throw new IllegalArgumentException("Data siswa tidak boleh null.");
        }
        if (!siswa.isDokumenLengkap()) {
            return new HasilSeleksi(getNamaJalur(), false, "Dokumen persyaratan belum lengkap.");
        }
        if (siswa.getJarak() > JARAK_MAKSIMAL) {
            return new HasilSeleksi(
                    getNamaJalur(),
                    false,
                    String.format("Jarak %.2f km melebihi batas maksimal %.2f km.",
                            siswa.getJarak(), JARAK_MAKSIMAL));
        }
        return new HasilSeleksi(
                getNamaJalur(),
                true,
                String.format("Dokumen lengkap dan jarak %.2f km memenuhi batas maksimal %.2f km.",
                        siswa.getJarak(), JARAK_MAKSIMAL));
    }

    @Override
    public String getNamaJalur() {
        return "ZONASI";
    }
}
