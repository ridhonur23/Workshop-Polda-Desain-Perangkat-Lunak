public class SeleksiUmum implements JalurSeleksi {
    @Override
    public HasilSeleksi evaluasi(Siswa siswa) {
        if (siswa == null) {
            throw new IllegalArgumentException("Data siswa tidak boleh null.");
        }
        if (!siswa.isDokumenLengkap()) {
            return new HasilSeleksi(getNamaJalur(), false, "Dokumen persyaratan belum lengkap.");
        }
        return new HasilSeleksi(getNamaJalur(), true, "Dokumen persyaratan lengkap.");
    }

    @Override
    public String getNamaJalur() {
        return "UMUM";
    }
}
