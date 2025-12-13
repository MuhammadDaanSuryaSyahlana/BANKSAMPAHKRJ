package com.example.sampahkrj

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class PenarikanUangActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_penarikan_uang)

        // Set pesan atau elemen lain sesuai kebutuhan
        val tvPenarikanUang: TextView = findViewById(R.id.tvPenarikanUang)
        tvPenarikanUang.text = "Proses penarikan uang Anda."
    }
}
