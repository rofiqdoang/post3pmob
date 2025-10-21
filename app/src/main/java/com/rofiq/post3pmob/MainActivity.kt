package com.rofiq.post3pmob

import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.rofiq.post3pmob.ResultActivity.Companion.DATA_EMAIL
import com.rofiq.post3pmob.ResultActivity.Companion.DATA_KELAMIN
import com.rofiq.post3pmob.ResultActivity.Companion.DATA_NAMA
import com.rofiq.post3pmob.ResultActivity.Companion.DATA_UMUR
import com.rofiq.post3pmob.ResultActivity.Companion.DATA_USER
import com.rofiq.post3pmob.databinding.ActivityMainBinding // Ganti dengan nama package Anda
import com.rofiq.post3pmob.databinding.ActivityResultBinding

class MainActivity : AppCompatActivity() {

    // Deklarasikan View Binding
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inflate layout menggunakan View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set listener untuk tombol submit
        binding.btnSubmit.setOnClickListener {
            submitForm()
        }
    }

    private fun submitForm() {
        // Ambil data dari semua input field
        val fullName = binding.etFullName.text.toString().trim()
        val username = binding.etUsername.text.toString().trim()
        val age = binding.etAge.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val confirmPassword = binding.etConfirmPassword.text.toString().trim()

        // Ambil data dari RadioGroup
        val selectedGenderId = binding.rgGender.checkedRadioButtonId
        val gender = if (selectedGenderId != -1) {
            findViewById<RadioButton>(selectedGenderId).text.toString()
        } else {
            "" // Tidak ada yang dipilih
        }

        // --- VALIDASI ---

        // Cek apakah ada field yang kosong
        if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()) {
            Toast.makeText(this, "Isi data yang masih kosong", Toast.LENGTH_SHORT).show()
            return
        }

        // Cek apakah password dan konfirmasi password sama
        if (password != confirmPassword) {
            Toast.makeText(this, "Password tidak sama", Toast.LENGTH_SHORT).show()
            return
        }

        val intent = Intent(this@MainActivity, ResultActivity::class.java)
            .putExtra(DATA_NAMA, fullName)
            .putExtra(DATA_USER, username)
            .putExtra(DATA_UMUR, age)
            .putExtra(DATA_EMAIL, email)
            .putExtra(DATA_KELAMIN, gender)
        startActivity(intent)
    }
}