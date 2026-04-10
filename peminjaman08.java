// Class untuk menyimpan data peminjaman dan menghitung denda keterlambatan

class peminjaman08 {
   
    mahasiswa08 mhs;
    buku08 buku;
    int lamaPinjam;
    int batasPinjam = 5;
    int terlambat;
    int denda;

// Constructor: saat objek peminjaman dibuat, langsung hitung denda
        peminjaman08 (mahasiswa08 mhs, buku08 buku, int lamaPinjam) {
        this.mhs = mhs;
        this.buku = buku;
        this.lamaPinjam = lamaPinjam;
        hitungDenda ();
    }

// Method untuk menghitung keterlambatan dan denda
    void hitungDenda () {
        if (lamaPinjam > batasPinjam) {
            terlambat = lamaPinjam - batasPinjam;
            denda = terlambat * 2000;
        
        } else {
        terlambat = 0;
        denda = 0;
        }
    }

// Method untuk menampilkan detail peminjaman 
    void tampilPeminjaman () {
    System.out.println (mhs.nama + " | " + buku.judul + 
    " | Lama: " + lamaPinjam + 
    " | Terlambat: " + terlambat +
    " | Denda: " + denda);

    }
}
