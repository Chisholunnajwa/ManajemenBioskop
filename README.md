**Manajemen Bioskop**

Deskripsi Singkat
Program ini merupakan aplikasi simulasi manajemen bioskop sederhana berbasis console (CLI) yang dibuat menggunakan Java.
Aplikasi ini memungkinkan pengguna untuk:
Melihat daftar film yang tersedia.
Mencari film berdasarkan judul.
Membeli tiket film dan melihat total harga pembelian.

Desain Class

Berikut adalah diagram sederhana hubungan antar class:
```
+-----------------+
|     Film        |
+-----------------+
| - judul: String |
| - genre: String |
| - durasi: int   |
+-----------------+
| + tampilkanInfo() |
+-----------------+

         ▲
         │
         │ digunakan oleh
         ▼

+------------------+
|     Tiket        |
+------------------+
| - film: Film     |
| - jumlah: int    |
| - harga: double  |
+------------------+
| + hitungTotal()  |
| + tampilkanTiket()|
+------------------+

         ▲
         │
         │ digunakan oleh
         ▼

+---------------------+
|  ManajemenFilm      |
+---------------------+
| - daftarFilm: Film[]|
| - jumlahFilm: int   |
+---------------------+
| + tambahFilm()      |
| + tampilkanSemuaFilm() |
| + cariFilm()        |
+---------------------+

         ▲
         │
         │ digunakan oleh
         ▼

+----------------+
|     Main       |
+----------------+
| + main()       |
+----------------+
```
Petunjuk Menjalankan Program
1. Buka project di Apache NetBeans atau VS Code (dengan ekstensi Java).
2. Pastikan semua file berada dalam package Bioskop.
3. Klik kanan pada Main.java → Run File (Shift + F6).
4. Program akan menampilkan menu utama:
   
<img width="601" height="272" alt="image" src="https://github.com/user-attachments/assets/0691368b-7809-4211-a275-260d25f854eb" />

Struktur Program
Semua file berada dalam satu package bernama Bioskop, dengan empat kelas utama:
1. Film.java

   Berisi data dan atribut film seperti judul, genre, dan durasi. Menyediakan method untuk menampilkan informasi film.
3. Tiket.java

   Menyimpan detail tiket yang dibeli (film, jumlah tiket, harga per tiket). Menghitung total harga dan menampilkan detail tiket pembelian.
5. ManajemenFilm.java

   Berfungsi untuk mengelola daftar film. Dapat menambah film baru, menampilkan seluruh film, dan mencari film berdasarkan judul.
7. Main.java

   Kelas utama yang berisi method main() dan menampilkan menu utama aplikasi. Mengatur interaksi dengan pengguna melalui input keyboard.
