package com.example.tanamanpintar

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.tanamanpintar.data.local.SmartGardenDatabase
import com.example.tanamanpintar.data.repository.SmartGardenRepository
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi database dan buat data default secara asinkron jika database masih kosong
        val database = SmartGardenDatabase.getDatabase(this)
        val repository = SmartGardenRepository(database)
        lifecycleScope.launch {
            repository.createDefaultGardenIfNeeded()
        }

        // Membuat delay/penundaan selama 3000 milidetik (3 detik)
        Handler(Looper.getMainLooper()).postDelayed({
            // Perintah untuk pindah ke halaman_2 secara otomatis
            val intent = Intent(this, halaman_2::class.java)
            startActivity(intent)

            // finish() digunakan agar ketika pengguna menekan tombol 'Back' di HP,
            // aplikasi langsung keluar dan tidak kembali lagi ke halaman pertama
            finish()
        }, 3000) // 3000 ms = 3 detik
    }
}