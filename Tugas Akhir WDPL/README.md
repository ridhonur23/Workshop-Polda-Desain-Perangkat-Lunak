# Sistem PPDB Java — Strategy Pattern + Factory Method

Program console untuk simulasi pendaftaran dan seleksi siswa melalui jalur Zonasi, Prestasi, dan Umum.

## Design Pattern yang digunakan

### 1. Strategy Pattern
- `JalurSeleksi`: Strategy Interface.
- `SeleksiZonasi`, `SeleksiPrestasi`, `SeleksiUmum`: Concrete Strategy.
- `PPDBService`: memilih dan menjalankan strategi seleksi.
- `HasilSeleksi`: hasil evaluasi yang memuat jalur, status, dan alasan.

Setiap jalur memiliki aturan evaluasi yang berbeda, tetapi mengikuti interface `JalurSeleksi`.

### 2. Factory Method
- `JalurSeleksiFactory`: Creator abstrak dengan Factory Method `buatStrategi()`.
- `ZonasiFactory`, `PrestasiFactory`, `UmumFactory`: Concrete Creator yang membuat strategi masing-masing.
- `Main` memilih concrete factory; `PPDBService` tidak perlu membuat objek strategi secara langsung.

Contoh:
```java
JalurSeleksiFactory factory = new ZonasiFactory();
HasilSeleksi hasil = ppdb.prosesSeleksi(nisn, factory);
```

## Kriteria seleksi simulasi
- **Zonasi:** dokumen lengkap dan jarak rumah maksimal 3 km.
- **Prestasi:** dokumen lengkap dan nilai minimal 85.
- **Umum:** dokumen persyaratan lengkap.

> Catatan: aturan di atas hanya contoh pembelajaran, bukan ketentuan resmi PPDB.

## Validasi dan pengelolaan data
- NISN dan nama wajib diisi; jarak tidak boleh negatif; nilai harus 0-100.
- NISN duplikat ditolak tanpa membedakan huruf besar/kecil.
- Layanan mengembalikan hasil dan statistik, sementara `Main` mengelola interaksi konsol.
- Daftar siswa yang dibaca dari layanan tidak dapat dimodifikasi oleh pemanggil.

## Cara menjalankan
Pastikan Java JDK terpasang. Buka terminal pada folder project, lalu jalankan:

```bash
javac *.java
java Main
```

## Diagram kelas (Mermaid)
```mermaid
classDiagram
    class JalurSeleksi {
        <<interface>>
        +evaluasi(Siswa) HasilSeleksi
        +getNamaJalur() String
    }
    class SeleksiZonasi
    class SeleksiPrestasi
    class SeleksiUmum
    class JalurSeleksiFactory {
        +buatStrategi() JalurSeleksi
    }
    class ZonasiFactory
    class PrestasiFactory
    class UmumFactory
    class HasilSeleksi
    class PPDBService
    class Siswa

    JalurSeleksi <|.. SeleksiZonasi
    JalurSeleksi <|.. SeleksiPrestasi
    JalurSeleksi <|.. SeleksiUmum
    JalurSeleksiFactory <|-- ZonasiFactory
    JalurSeleksiFactory <|-- PrestasiFactory
    JalurSeleksiFactory <|-- UmumFactory
    ZonasiFactory ..> SeleksiZonasi : creates
    PrestasiFactory ..> SeleksiPrestasi : creates
    UmumFactory ..> SeleksiUmum : creates
    PPDBService ..> JalurSeleksiFactory : uses
    PPDBService ..> JalurSeleksi : executes
    JalurSeleksi ..> HasilSeleksi : returns
    PPDBService o-- Siswa : manages
```
