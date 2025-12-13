package com.example.sampahkrj

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton

class SetorSampahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_setor_sampah)

        // Set pesan atau elemen lain sesuai kebutuhan
        val cvSetorSampah: TextView = findViewById(R.id.cvSetorSampah)
        cvSetorSampah.text = "Silakan setor sampah Anda di sini."
    }
}
