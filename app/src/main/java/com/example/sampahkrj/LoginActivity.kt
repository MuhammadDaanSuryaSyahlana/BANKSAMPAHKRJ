package com.example.sampahkrj

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView   // ⬅️ TAMBAHAN
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var tvKeDaftar: TextView      // ⬅️ TAMBAHAN
    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // SharedPreferences yang sama dengan di DaftarActivity
        sharedPref = getSharedPreferences("USER_PREF", MODE_PRIVATE)

        // Hubungkan dengan komponen XML
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvKeDaftar = findViewById(R.id.tvKeDaftar)   // ⬅️ ambil TextView dari layout

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            // 1. Validasi input kosong
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Email dan Password tidak boleh kosong!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // 2. Ambil data yang tersimpan saat daftar
            val savedEmail = sharedPref.getString("USER_EMAIL", null)
            val savedPassword = sharedPref.getString("USER_PASSWORD", null)

            if (savedEmail == null || savedPassword == null) {
                Toast.makeText(
                    this,
                    "Belum ada akun terdaftar, silakan daftar terlebih dahulu.",
                    Toast.LENGTH_SHORT
                ).show()

                startActivity(Intent(this, DaftarActivity::class.java))
                return@setOnClickListener
            }

            // 3. Cocokkan email & password
            if (email == savedEmail && password == savedPassword) {
                Toast.makeText(this, "Login berhasil!", Toast.LENGTH_SHORT).show()

                // Kirim EMAIL ke DashboardActivity
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("EXTRA_EMAIL", email)
                startActivity(intent)
                finish() // supaya tidak bisa balik ke login dengan tombol back
            } else {
                Toast.makeText(
                    this,
                    "Email atau Password salah!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // 🔹 Kalau belum punya akun → pindah ke DaftarActivity
        tvKeDaftar.setOnClickListener {
            startActivity(Intent(this, DaftarActivity::class.java))
        }
    }
}
