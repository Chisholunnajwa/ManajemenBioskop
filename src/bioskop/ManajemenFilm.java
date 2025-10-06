/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bioskop;

/**
 *
 * @author Chisholunnajwa
 */
public class ManajemenFilm {
    private Film[] daftarFilm;
    private int jumlahFilm;

    public ManajemenFilm(int kapasitas) {
        daftarFilm = new Film[kapasitas];
        jumlahFilm = 0;
    }

    public void tambahFilm(Film film) {
        if (jumlahFilm < daftarFilm.length) {
            daftarFilm[jumlahFilm] = film;
            jumlahFilm++;
            System.out.println("Film \"" + film.getJudul() + "\" berhasil ditambahkan!");
        } else {
            System.out.println("Kapasitas film sudah penuh!");
        }
    }

    public void tampilkanSemuaFilm() {
        System.out.println("\n🎞 Daftar Film di " + Film.BIOSKOP_NAMA);
        for (int i = 0; i < jumlahFilm; i++) {
            System.out.println((i + 1) + ". " + daftarFilm[i].getJudul() + " - " + daftarFilm[i].getGenre());
        }
        System.out.println();
    }

    public Film cariFilm(String judul) {
    for (int i = 0; i < jumlahFilm; i++) {
        if (daftarFilm[i].getJudul().toLowerCase().contains(judul.toLowerCase())) {
            return daftarFilm[i];
        }
    }
    return null;
    }
}

