/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bioskop;

/**
 *
 * @author Chisholunnajwa
 */
public class Tiket {
  private Film film;
    private int jumlah;
    private double harga;

    public Tiket(Film film, int jumlah, double harga) {
        this.film = film;
        this.jumlah = jumlah;
        this.harga = harga;
    }

    public double hitungTotal() {
        return jumlah * harga;
    }

    public void tampilkanTiket() {
        System.out.println("===== DETAIL TIKET =====");
        film.tampilkanInfo();
        System.out.println("Jumlah Tiket: " + jumlah);
        System.out.println("Harga per Tiket: Rp" + harga);
        System.out.println("Total Pembayaran: Rp" + hitungTotal());
        System.out.println("========================\n");
    }
}  

