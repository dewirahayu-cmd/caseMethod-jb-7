// Class untuk menyimpan data mahasiswa
class mahasiswa08 {

String nim;
String nama;
String prodi;

// Constructor: dijalankan saat objek mahasiswa dibuat
mahasiswa08 (String nim, String nama, String prodi) {
    this.nim = nim;
    this.nama = nama;
    this.prodi = prodi;
}

// Method untuk menampilkan data mahasiswa ke outputnya
void tampilMahasiswa () {
    System.out.println("NIM:  " + nim + " | Nama: " + nama + " | Prodi: " + prodi ) ;
   
    }
}
