package com.example.sampahkrj

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DaftarActivity : AppCompatActivity() {

    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText
    private lateinit var btnDaftar: Button
    private lateinit var tvKeLogin: TextView
    private lateinit var sharedPref: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)   // atau activity_daftar

        sharedPref = getSharedPreferences("USER_PREF", MODE_PRIVATE)

        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)
        btnDaftar = findViewById(R.id.btnDaftar)
        tvKeLogin = findViewById(R.id.tvKeLogin)

        btnDaftar.setOnClickListener {
            simpanAkun()
        }

        // 🔹 jika SUDAH punya akun, langsung ke LoginActivity
        tvKeLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun simpanAkun() {
        val email = edtEmail.text.toString().trim()
        val password = edtPassword.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Email dan password tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Format email tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        if (password.length < 6) {
            Toast.makeText(this, "Password minimal 6 karakter", Toast.LENGTH_SHORT).show()
            return
        }

        sharedPref.edit()
            .putString("USER_EMAIL", email)
            .putString("USER_PASSWORD", password)
            .apply()

        Toast.makeText(this, "Akun berhasil didaftarkan!", Toast.LENGTH_SHORT).show()

        // Setelah daftar, arahkan ke login
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
