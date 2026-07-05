# Analisis Struktur Kode dan Database Urban Sprout

## 1. Analisis Struktur Kode

Aplikasi "Urban Sprout" dibangun menggunakan arsitektur tradisional Android (XML Layouts & Kotlin Activities). Berikut adalah analisis struktur utamanya:

### `MainActivity.kt` & `activity_main.xml`
File ini berfungsi sebagai **Splash Screen**. Terdapat implementasi logika delay selama 3 detik (3000 ms) menggunakan `Handler(Looper.getMainLooper()).postDelayed`. Setelah 3 detik berlalu, aplikasi akan secara otomatis memanggil `Intent` untuk menavigasi pengguna ke layar utama (`halaman_2`), lalu memanggil `finish()` agar pengguna tidak dapat kembali ke halaman ini saat menekan tombol "Back".

### `halaman_2.kt` & `halaman_2.xml`
File ini merepresentasikan **Dashboard Utama** aplikasi, yang memuat berbagai fungsionalitas UI berikut:
* **Banner Tanaman:** Menampilkan visual tanaman (Ficus Lyrata) dengan kondisinya ("Sangat Baik").
* **Monitoring Status (Sensor):** Menampilkan metrik data lingkungan tanaman, yaitu **Temperatur (24°C)** dan **Kelembaban (65%)**. Secara visual ini direpresentasikan menggunakan `MaterialCardView` dan komponen `ProgressBar`.
* **Kontrol Manual Aktuator:** Terdapat kontrol untuk "Pompa Air". Pada `halaman_2.kt`, saat tombol `btnAktifkanPompa` diklik, sistem mengecek state boolean `isPompaRunning`. Jika sedang mati, maka teks pompa dan warna tombol akan berubah menandakan pompa menyala (Aktif), begitu pula sebaliknya.
* **Fitur Penjadwalan:** Memuat informasi mengenai "Jadwal Selanjutnya", yaitu Pemupukan Organik. Ada event-listener (`setOnClickListener`) pada ikon kalender dan area kartu jadwal yang jika ditekan akan memunculkan popup `DatePickerDialog`. Saat pengguna memilih tanggal, teks jadwal (`tvJadwalSub`) akan diupdate secara langsung (dinamis) di antarmuka.

---

## 2. Gambar Skema Database (ER Diagram)

Berdasarkan analisis komponen antarmuka pengguna di atas, kita dapat merancang Entity-Relationship Diagram (ERD) untuk sistem backend/database lokal dari aplikasi ini. Diagram ini mencakup entitas Tanaman, data riwayat Sensor, status Perangkat/Aktuator, serta Jadwal otomatis.

```mermaid
erDiagram
    TANAMAN ||--o{ SENSOR_LOG : "mencatat data"
    TANAMAN ||--o{ PERANGKAT : "terhubung ke"
    TANAMAN ||--o{ JADWAL : "memiliki rencana"

    TANAMAN {
        int id_tanaman PK
        string nama "Contoh: Ficus Lyrata"
        string kondisi "Contoh: Sangat Baik"
        string gambar_url 
    }

    SENSOR_LOG {
        int id_log PK
        int id_tanaman FK
        float temperatur "Contoh: 24.0"
        float kelembaban "Contoh: 65.0"
        datetime waktu_catat 
    }

    PERANGKAT {
        int id_perangkat PK
        int id_tanaman FK
        string nama_perangkat "Contoh: Pompa Air"
        boolean status_aktif "true / false"
        datetime update_terakhir 
    }

    JADWAL {
        int id_jadwal PK
        int id_tanaman FK
        string jenis_kegiatan "Contoh: Pemupukan Organik"
        datetime waktu_pelaksanaan 
        boolean status_selesai 
    }
```

### Penjelasan Entitas:
1. **`TANAMAN`**: Merupakan data master yang merepresentasikan tanaman yang sedang dipantau oleh pengguna.
2. **`SENSOR_LOG`**: Tabel time-series untuk mencatat secara kronologis parameter cuaca atau tanah (suhu & kelembaban).
3. **`PERANGKAT`**: Mencatat status terkini dari aktuator cerdas (IoT) yang terhubung ke aplikasi, contohnya Pompa Air (menyala/mati).
4. **`JADWAL`**: Merupakan kalender tugas/perawatan tanaman berdasarkan input _DatePicker_, yang nantinya dapat diintegrasikan dengan notifikasi.
