package com.example.sampahkrj

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class JenisSampahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_jenis_sampah)

        // Set pesan atau elemen lain sesuai kebutuhan
        val tvJenisSampah: TextView = findViewById(R.id.tvJenisSampah)
        tvJenisSampah.text = "Jenis sampah yang dapat Anda setor."
    }
}
