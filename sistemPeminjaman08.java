// Class utama yang melaksanakan seluruh data dan operasi sistem peminjaman

class sistemPeminjaman08 {
    mahasiswa08[] daftarMhs;
    buku08[] daftarBuku;
    peminjaman08[] daftarPinjam;
 
    // Constructor: menginisialisasi semua data mahasiswa, buku, dan peminjaman
    sistemPeminjaman08() {
        daftarMhs = new mahasiswa08[]{
                new mahasiswa08("22001", "Andi", "Teknik Informatika"),
                new mahasiswa08("22002", "Budi", "Teknik Informatika"),
                new mahasiswa08("22003", "Citra", "Sistem Informasi Bisnis")
        };

        daftarBuku = new buku08[]{
                new buku08("B001", "Algoritma", 2020),
                new buku08("B002", "Basis Data", 2019),
                new buku08("B003", "Pemrograman", 2021),
                new buku08("B004", "Fisika", 2024)
        };

        // Setiap objek peminjaman otomatis menghitung dendanya saat dibuat
        daftarPinjam = new peminjaman08[]{
                new peminjaman08(daftarMhs[0], daftarBuku[0], 7),
                new peminjaman08(daftarMhs[1], daftarBuku[1], 3),
                new peminjaman08(daftarMhs[2], daftarBuku[2], 10),
                new peminjaman08(daftarMhs[2], daftarBuku[3], 6),
                new peminjaman08(daftarMhs[0], daftarBuku[1], 4)
        };
    }

    // Menampilkan
    void tampilSemuaMahasiswa() {
        System.out.println("\nDaftar Mahasiswa:");
        for (mahasiswa08 m : daftarMhs) {
            m.tampilMahasiswa();
        }
    }

    void tampilSemuaBuku() {
        System.out.println("\nDaftar Buku:");
        for (buku08 b : daftarBuku) {
            b.tampilBuku();
        }
    }

    void tampilSemuaPeminjaman() {
        System.out.println("\nData Peminjaman:");
        for (peminjaman08 p : daftarPinjam) {
            p.tampilPeminjaman();
        }
    }

    // Insertion Sort DESC berdasarkan denda
    void insertionSortByDenda() {
        peminjaman08[] sorted = daftarPinjam.clone();

        for (int i = 1; i < sorted.length; i++) {
            peminjaman08 temp = sorted[i];
            int j = i - 1;

            while (j >= 0 && sorted[j].denda < temp.denda) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = temp;
        }

        System.out.println("\nSetelah diurutkan (Denda terbesar ke terkecil):");
        for (peminjaman08 p : sorted) {
            p.tampilPeminjaman();
        }
    }

    // Menggunakan Binary Search (Membutuhkan data terurut berdasarkan NIM)
    void cariByNIM(String nim) {
        // Mengurutkan data secara Ascending berdasarkan NIM pakai Insertion Sort
        peminjaman08[] sorted = daftarPinjam.clone();
        for (int i = 1; i < sorted.length; i++) {
            peminjaman08 temp = sorted[i];
            int j = i - 1;
            while (j >= 0 && sorted[j].mhs.nim.compareTo(temp.mhs.nim) > 0) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = temp;
        }

         // Binary Search
        int left = 0; // Batas kiri pencarian
        int right = sorted.length - 1; // Batas kanan pencarian
        int foundIndex = -1;  // Menyimpan index hasilnya, -1 berarti belum ditemukan

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = sorted[mid].mhs.nim.compareTo(nim);

            if (cmp == 0) {
                foundIndex = mid;
                break;
            } else if (cmp < 0) {
                left = mid + 1; // NIM tengah lebih kecil dari x, maka cari di bagian kanan
            } else {
                right = mid - 1; // NIM tengah lebih besar dari x, maka cari di bagian kiri
            }
        }

        // Menampilkan hasil (termasuk jika 1 anak pinjam lebih dari 1 buku)
        if (foundIndex != -1) {
            System.out.println("\nHasil pencarian untuk NIM " + nim + ":");

            // batas awal
            int start = foundIndex;
            while (start > 0 && sorted[start - 1].mhs.nim.equals(nim)) {
                start--;
            }
            // batas akhir
            int end = foundIndex;
            while (end < sorted.length - 1 && sorted[end + 1].mhs.nim.equals(nim)) {
                end++;
            }

            // Tampilkan semua peminjaman 
            for (int i = start; i <= end; i++) {
                sorted[i].tampilPeminjaman();
            }
        } else {
            System.out.println("\nData dengan NIM " + nim + " tidak ditemukan.");
        }
    }

    // Modifikasi menggunakan linear search berdasarkan judul buku
    void cariByJudul(String judul) {
        boolean ditemukan = false;

        System.out.println("\nHasil pencarian untuk judul \"" + judul + "\":");

        for (peminjaman08 p : daftarPinjam) {
            if (p.buku.judul.equalsIgnoreCase(judul)) {
                p.tampilPeminjaman();
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Data dengan judul \"" + judul + "\" tidak ditemukan.");
        }
    }
}

                // Insertion Sort DESC berdasarkan denda
                // void insertionSortByDenda() {
                //     peminjaman08[] sorted = daftarPinjam.clone();
            
                //     for (int i = 1; i < sorted.length; i++) {
                //         peminjaman08 temp = sorted[i];
                //         int j = i;
                //         while (j > 0 && sorted[j - 1].denda < temp.denda) {
                //             sorted[j] = sorted[j - 1];
                //             j--;
                //         }
                //         sorted[j] = temp;
                //     }
            
                //     System.out.println("\nSetelah diurutkan (dari denda terbesar):");
                //     for (peminjaman08 p : sorted) {
                //         p.tampilPeminjaman();
                //     }
                // }
            
                // sequential berdasarkan NIM secara ascending 
                // void cariByNIM(String nim) {
                //     boolean ditemukan = false;
                //     for (peminjaman08 p : daftarPinjam) {
                //         if (p.mhs.nim.equals(nim)) {
                //             if (!ditemukan) {
                //                 System.out.println("\nHasil pencarian NIM " + nim + ":");
                //                 ditemukan = true;
                //             }
                //             p.tampilPeminjaman();
                //         }
                //     }
                //     if (!ditemukan) {
                //         System.out.println("\nData dengan NIM " + nim + " tidak ditemukan.");
                //     }