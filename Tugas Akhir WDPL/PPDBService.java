import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class PPDBService {
    private final Map<String, Siswa> daftarSiswa = new LinkedHashMap<>();

    public boolean daftarSiswa(Siswa siswa) {
        if (siswa == null) {
            throw new IllegalArgumentException("Data siswa tidak boleh null.");
        }
        String kunci = normalisasiNisn(siswa.getNisn());
        if (daftarSiswa.containsKey(kunci)) {
            return false;
        }
        daftarSiswa.put(kunci, siswa);
        return true;
    }

    public HasilSeleksi prosesSeleksi(String nisn, JalurSeleksiFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("Factory jalur seleksi tidak boleh null.");
        }
        Siswa siswa = cariSiswa(nisn);
        if (siswa == null) {
            throw new IllegalArgumentException("Siswa dengan NISN tersebut tidak ditemukan.");
        }
        JalurSeleksi strategi = factory.buatStrategi();
        if (strategi == null) {
            throw new IllegalStateException("Factory tidak menghasilkan strategi seleksi.");
        }
        HasilSeleksi hasil = strategi.evaluasi(siswa);
        if (hasil == null) {
            throw new IllegalStateException("Strategi tidak menghasilkan hasil seleksi.");
        }
        siswa.setStatus(hasil.getStatus());
        return hasil;
    }

    public Siswa cariSiswa(String nisn) {
        if (nisn == null || nisn.trim().isEmpty()) {
            return null;
        }
        return daftarSiswa.get(normalisasiNisn(nisn));
    }

    public List<Siswa> getDaftarSiswa() {
        return Collections.unmodifiableList(new ArrayList<>(daftarSiswa.values()));
    }

    public int getJumlahPendaftar() {
        return daftarSiswa.size();
    }

    public Map<StatusPendaftaran, Integer> hitungStatistik() {
        int belum = 0, lulus = 0, tidakLulus = 0;
        for (Siswa siswa : daftarSiswa.values()) {
            switch (siswa.getStatus()) {
                case BELUM_DISELEKSI: belum++; break;
                case LULUS: lulus++; break;
                case TIDAK_LULUS: tidakLulus++; break;
            }
        }

        Map<StatusPendaftaran, Integer> statistik = new LinkedHashMap<>();
        statistik.put(StatusPendaftaran.BELUM_DISELEKSI, belum);
        statistik.put(StatusPendaftaran.LULUS, lulus);
        statistik.put(StatusPendaftaran.TIDAK_LULUS, tidakLulus);
        return Collections.unmodifiableMap(statistik);
    }

    private String normalisasiNisn(String nisn) {
        return nisn.trim().toUpperCase(Locale.ROOT);
    }
}
