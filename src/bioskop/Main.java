/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bioskop;

import java.util.Scanner;

/**
 *
 * @author Chisholunnajwa
 */
    import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ManajemenFilm manajemen = new ManajemenFilm(5);

        // Tambah beberapa film default
        manajemen.tambahFilm(new Film("Inside Out 2", "Animasi", 95));
        manajemen.tambahFilm(new Film("Avengers: Endgame", "Aksi", 181));
        manajemen.tambahFilm(new Film("Laskar Pelangi", "Drama", 120));

        // Loop menu
        while (true) {
            System.out.println("=== MENU BIOSKOP ===");
            System.out.println("1. Lihat Daftar Film");
            System.out.println("2. Beli Tiket");
            System.out.println("3. Cari Film");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {
                case 1:
                    manajemen.tampilkanSemuaFilm();
                    break;
                case 2:
                    System.out.print("Masukkan judul film: ");
                    String judul = input.nextLine();
                    Film filmDipilih = manajemen.cariFilm(judul);
                    if (filmDipilih != null) {
                        System.out.print("Jumlah tiket: ");
                        int jumlah = input.nextInt();
                        try {
                            if (jumlah <= 0) throw new Exception("Jumlah tiket tidak valid!");
                            Tiket tiket = new Tiket(filmDipilih, jumlah, 45000);
                            tiket.tampilkanTiket();
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Film tidak ditemukan!");
                    }
                    break;
                case 3:
                    System.out.print("Masukkan judul film yang dicari: ");
                    String cari = input.nextLine();
                    Film hasil = manajemen.cariFilm(cari);
                    if (hasil != null) hasil.tampilkanInfo();
                    else System.out.println("Film tidak ditemukan!");
                    break;
                case 4:
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    input.close();
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
            System.out.println();
        }
    }
}

