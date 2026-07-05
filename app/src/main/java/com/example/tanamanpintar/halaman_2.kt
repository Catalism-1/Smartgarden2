package com.example.tanamanpintar

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import java.util.Calendar

class halaman_2 : AppCompatActivity() {

    // Deklarasi variabel di luar onCreate
    private lateinit var tvPompaStatus: TextView
    private lateinit var btnAktifkanPompa: MaterialButton
    private lateinit var tvJadwalSub: TextView // Tambahkan deklarasi untuk teks jadwal
    private var isPompaRunning = false // Status untuk melacak pompa aktif/nonaktif

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.halaman_2)

        // Inisialisasi komponen view berdasarkan ID di XML
        val imgAvatar = findViewById<ImageView>(R.id.imgAvatar)
        val btnSettings = findViewById<ImageView>(R.id.btnSettings)
        val cardBanner = findViewById<MaterialCardView>(R.id.cardBanner)
        val cardJadwal = findViewById<MaterialCardView>(R.id.cardJadwal)
        val iconKalender = findViewById<ImageView>(R.id.iconKalender)

        tvPompaStatus = findViewById(R.id.tvPompaStatus)
        btnAktifkanPompa = findViewById(R.id.btnAktifkanPompa)
        tvJadwalSub = findViewById(R.id.tvJadwalSub) // Hubungkan ID XML ke variabel Kotlin

        // Logika klik tombol untuk menyalakan/mematikan pompa air
        btnAktifkanPompa.setOnClickListener {
            if (!isPompaRunning) {
                // Jika pompa mati -> Nyalakan
                isPompaRunning = true
                tvPompaStatus.text = "Aktif"
                tvPompaStatus.setTextColor(resources.getColor(android.R.color.holo_green_dark, null))
                btnAktifkanPompa.text = "Matikan Pompa"
            } else {
                // Jika pompa hidup -> Matikan
                isPompaRunning = false
                tvPompaStatus.text = "Nonaktif"
                tvPompaStatus.setTextColor(resources.getColor(android.R.color.darker_gray, null))
                btnAktifkanPompa.text = "Aktifkan Pompa"
            }
        }

        // --- LOGIKA KLIK KALENDER DENGAN PERUBAHAN TEKS ---
        val bukaKalenderDialog = Runnable {
            val c = Calendar.getInstance()
            val year = c.get(Calendar.YEAR)
            val month = c.get(Calendar.MONTH)
            val day = c.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                // Format teks tanggal baru (Bulan ditambah 1 karena index Januari dimulai dari 0)
                val tanggalBaru = "$selectedDay/${selectedMonth + 1}/$selectedYear"

                // Mengubah teks di dalam Card Hijau secara dinamis!
                tvJadwalSub.text = "Pemupukan Organik - Tgl $tanggalBaru (08:00)"

                Toast.makeText(this, "Jadwal diperbarui ke: $tanggalBaru", Toast.LENGTH_SHORT).show()
            }, year, month, day)

            datePickerDialog.show()
        }

        // Aksi ketika kartu jadwal (warna hijau) diklik
        cardJadwal.setOnClickListener {
            bukaKalenderDialog.run()
        }

        // Aksi ketika ikon kalender kecil diklik
        iconKalender.setOnClickListener {
            bukaKalenderDialog.run()
        }
    }
}