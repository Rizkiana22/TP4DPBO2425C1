# TP4DPBO2425C1

## Janji
Saya **Muhammad Rizkiana Pratama** dengan **NIM 2404421** mengerjakan Tugas Praktikum 4 dalam mata kuliah Desain dan Pemrograman Berorientasi Objek untuk Keberkahan-Nya maka saya tidak akan melakukan kecurangan seperti yang telah dispesifikasikan. Aamiin.

Aplikasi ini merupakan program **manajemen data CRUD** berbasis **Java Swing GUI**.  
Pengguna dapat menambahkan, mengubah, dan menghapus data produk dengan atribut seperti ID, nama, harga, kategori, dan kondisi (baru/bekas).


## Desain Program (Konsep OOP)

Program ini menerapkan prinsip **Object-Oriented Programming (OOP)** melalui dua class utama:

### 1. `Product`
Kelas ini merepresentasikan **entitas produk** dengan atribut:
- `id` → ID unik produk  
- `nama` → nama produk  
- `harga` → harga produk (tipe `double`)  
- `kategori` → kategori produk (misalnya "Laptop", Smartphone, Aksesoris, Komponen, Perangkat Rumah Tangga, dsb.)  
- `kondisi` → status produk (`Baru` atau `Bekas`)

Kelas ini memiliki:
- **Constructor** untuk inisialisasi data produk  
- **Getter & Setter** untuk semua atribut

### 2. `ProductMenu`
Kelas ini mengatur **antarmuka pengguna (GUI)** serta logika **CRUD**.

Fungsi:
- Menampilkan tabel produk
- Menangani event tombol (`Add`, `Update`, `Delete`, `Clear`)
- Mengatur form input dan sinkronisasi dengan data di ArrayList

---

## Fitur dan Fungsi


**Add Data** Menambahkan produk baru dari form ke daftar (ArrayList)
**Update Data** Mengubah data produk yang diklik di tabel
**Delete Data** Menghapus produk dari daftar dengan konfirmasi
**Cancel / Clear Form** Mengosongkan semua input form
**Tabel Produk** Menampilkan seluruh data produk dengan kolom: No, ID, Nama, Harga, Kategori, Kondisi


## Tampilan UI

<img width="911" height="743" alt="Screenshot 2025-10-07 152851" src="https://github.com/user-attachments/assets/7c68faad-85cc-4e79-acbf-d21e618f2808" />


## Penjelasan Alur Program

### 1. Inisialisasi Window
Program dimulai di `main()`, di mana objek `ProductMenu` dibuat, ukuran jendela diatur, dan GUI ditampilkan di tengah layar.

```java
public static void main(String[] args) {
    ProductMenu menu = new ProductMenu();
    menu.setSize(700, 600);
    menu.setLocationRelativeTo(null);
    menu.setVisible(true);
}
```

### 2. Input Data
User mengisi form (ID, Nama, Harga, Kategori, Kondisi) lalu klik tombol Add untuk menambah produk ke tabel.

### 3. Update Data
User memilih baris di tabel, data muncul di form, lalu dapat diubah dengan klik Update.

### 4. Delete Data
User memilih baris, klik Delete, lalu muncul konfirmasi sebelum data benar-benar dihapus.

### 5. Clear Form
Tombol Cancel / Clear digunakan untuk mengosongkan semua field input.


## Dokumentasi

![Animation](https://github.com/user-attachments/assets/122eedc6-6e3b-43a5-ab3f-b18fe2e9b6cf)


