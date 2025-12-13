package com.example.sampahkrj

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class SaldoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_saldo)

        // Set nilai saldo jika diperlukan
        val tvSaldo: TextView = findViewById(R.id.tvSaldo)
        tvSaldo.text = "Rp. 1,000,000" // Contoh saldo
    }
}