package com.example.sampahkrj

import android.annotation.SuppressLint
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnGoToLogin: Button
    private lateinit var tvWelcome: TextView
    private lateinit var tvPrompt: TextView
    private lateinit var sharedPref: SharedPreferences

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi SharedPreferences
        sharedPref = getSharedPreferences("USER_PREF", MODE_PRIVATE)

        // Cek apakah user sudah punya akun
        val savedEmail = sharedPref.getString("USER_EMAIL", null)
        val savedPassword = sharedPref.getString("USER_PASSWORD", null)

        // Jika email & password belum ada → langsung arahkan ke halaman daftar
        if (savedEmail == null || savedPassword == null) {
            val intent = Intent(this, DaftarActivity::class.java)
            startActivity(intent)
            finish()
            return
        }

        // Jika user SUDAH daftar → tampilkan halaman utama biasa
        btnGoToLogin = findViewById(R.id.btnGoToLogin)
        tvWelcome = findViewById(R.id.tvWelcome)
        tvPrompt = findViewById(R.id.tvPrompt)

        // Tombol masuk → login
        btnGoToLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
