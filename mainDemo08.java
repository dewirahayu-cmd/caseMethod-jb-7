import java.util.Scanner;
public class mainDemo08 {
    public static void main(String[] args) {

        sistemPeminjaman08 sistem = new sistemPeminjaman08();
        Scanner sc = new Scanner(System.in);
        int pilih;

        // Loop do-while program terus berjalan sampai user memilih 0 (keluar)

        do {
            System.out.println("\n=== SISTEM PEMINJAMAN RUANG BACA JTI ===");
            System.out.println("1. Tampilkan Mahasiswa");
            System.out.println("2. Tampilkan Buku");
            System.out.println("3. Tampilkan Peminjaman");
            System.out.println("4. Urutkan Berdasarkan Denda");
            System.out.println("5. Cari Berdasarkan NIM");
            System.out.println("6. Cari Berdasarkan Judul Buku"); // ← BARU
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilih = Integer.parseInt(sc.nextLine());

            switch (pilih) {
                case 1:
                    sistem.tampilSemuaMahasiswa();
                    break;
                case 2:
                    sistem.tampilSemuaBuku();
                    break;
                case 3:
                    sistem.tampilSemuaPeminjaman();
                    break;
                case 4:
                    sistem.insertionSortByDenda();
                    break;
                case 5:
                    System.out.print("Masukkan NIM yang dicari: ");
                    String nim = sc.nextLine();
                    sistem.cariByNIM(nim);
                    break;
                case 6: // Hasil modifikasi
                    System.out.print("Masukkan Judul Buku yang dicari: ");
                    String judul = sc.nextLine();
                    sistem.cariByJudul(judul);
                    break;
                case 0:
                    System.out.println("Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, silahkan coba lagi.");
            }

        } while (pilih != 0);

        sc.close();
    }
}