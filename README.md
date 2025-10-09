**Manajemen Bioskop**

Deskripsi Singkat
Program ini merupakan aplikasi simulasi manajemen bioskop sederhana berbasis console (CLI) yang dibuat menggunakan Java.
Aplikasi ini memungkinkan pengguna untuk: Melihat daftar film yang tersedia, mencari film berdasarkan judul, membeli tiket film dan melihat total harga pembelian.
Aplikasi ini dibuat menggunakan bahasa Java dan menerapkan konsep Pemrograman Berorientasi Objek (OOP) seperti: Class dan Object, Encapsulation, Method dan Constructor, Konstanta, Array dan Looping, Exception Handling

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

Penjelasan Singkat:

a. Film → menyimpan data film seperti judul, genre, dan durasi.

b. Tiket → menyimpan informasi pembelian tiket untuk film tertentu.

c. ManajemenFilm → mengatur daftar film yang tersedia dan pencarian film.

d. Main → menjadi pusat logika utama (menampilkan menu dan interaksi dengan pengguna).

Contoh Penggunaan Fitur Utama 
1. Menampilkan Daftar Film
   
   <img width="789" height="231" alt="image" src="https://github.com/user-attachments/assets/0ff58964-75ff-46a0-ba83-8f415f9315c7" />

2. Membeli Tiket

   <img width="789" height="231" alt="image" src="https://github.com/user-attachments/assets/ca74ad16-bedc-4948-a0b5-eab29d285295" />

3. Mencari Film

   <img width="793" height="210" alt="image" src="https://github.com/user-attachments/assets/291b2320-df89-4953-a877-bfb969909893" />

Petunjuk Menjalankan Program
1. Buka project di Apache NetBeans (dengan ekstensi Java).
2. Pastikan semua file berada dalam package Bioskop.
3. Klik kanan pada Main.java → Run File (Shift + F6).
4. Program akan menampilkan menu utama:
   
<img width="601" height="272" alt="image" src="https://github.com/user-attachments/assets/0691368b-7809-4211-a275-260d25f854eb" />

Link video Youtube: 
https://youtu.be/a5lNP7rlpP0 
