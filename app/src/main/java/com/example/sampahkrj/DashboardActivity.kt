package com.example.sampahkrj

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri      // ⬅️ TAMBAHAN IMPORT
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton

class DashboardActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // 1. AMBIL EMAIL DARI LOGIN
        val email = intent.getStringExtra("EXTRA_EMAIL")

        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)

        tvWelcome.text = "Selamat Datang"
        tvEmail.text = email ?: "Tidak ditemukan"

        // 2. TOMBOL LOGOUT
        val btnLogout = findViewById<Button>(R.id.btnLogout)
        btnLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // 3. TOMBOL LIHAT LOKASI → BUKA GOOGLE MAPS
        val btnLihatLokasi = findViewById<MaterialButton>(R.id.btnLihatLokasi)
        btnLihatLokasi.setOnClickListener {
            // Koordinat Rumah Daan / Sinduadi Sleman
            val gmmIntentUri = Uri.parse(
                "geo:-7.755310,110.361550?q=-7.755310,110.361550(Rumah Daan)"
            )

            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")

            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                Toast.makeText(this, "Google Maps tidak terpasang", Toast.LENGTH_SHORT).show()
            }
        }

        // 4. CARD SALDO
        val cvSaldo = findViewById<CardView>(R.id.cvSaldo)
        cvSaldo.setOnClickListener {
            val intent = Intent(this, SaldoActivity::class.java)
            startActivity(intent)
        }

        // 5. MENU SETOR SAMPAH
        val btnSetorSampah = findViewById<MaterialButton>(R.id.btnSetorSampah)
        btnSetorSampah.setOnClickListener {
            startActivity(Intent(this, SetorSampahActivity::class.java))
        }

        // 6. MENU PENARIKAN UANG
        val btnPenarikanUang = findViewById<MaterialButton>(R.id.btnPenarikanUang)
        btnPenarikanUang.setOnClickListener {
            startActivity(Intent(this, PenarikanUangActivity::class.java))
        }

        // 7. MENU RIWAYAT SETOR
        val btnRiwayatSetor = findViewById<MaterialButton>(R.id.btnRiwayatSetor)
        btnRiwayatSetor.setOnClickListener {
            startActivity(Intent(this, RiwayatSetorActivity::class.java))
        }

        // 8. MENU JENIS SAMPAH
        val btnJenisSampah = findViewById<MaterialButton>(R.id.btnJenisSampah)
        btnJenisSampah.setOnClickListener {
            startActivity(Intent(this, JenisSampahActivity::class.java))
        }
    }
}
