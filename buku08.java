// Class untuk menyimpan data buku yang tersedia di ruang baca
class buku08 {

    String kodeBuku;
    String judul;
    int tahunTerbit;
    
// Constructor: dijalankan saat objek buku dibuat
    buku08(String kode, String judul, int tahun) {
        this.kodeBuku    = kode;
        this.judul       = judul;
        this.tahunTerbit = tahun;
    }

// Method untuk menampilkan data buku ke konsol
    void tampilBuku() {
        System.out.println("Kode: " + kodeBuku + " | Judul: " + judul + " | Tahun: " + tahunTerbit);
    }
}
