package com.example.sampahkrj

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class RiwayatSetorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat_setor)

        // Set pesan atau elemen lain sesuai kebutuhan
        val tvRiwayatSetor: TextView = findViewById(R.id.tvRiwayatSetor)
        tvRiwayatSetor.text = "Riwayat setor sampah Anda."
    }
}
