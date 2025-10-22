package com.naufal.post_pertemuan3

import androidx.appcompat.app.AlertDialog
import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etAge = findViewById<EditText>(R.id.etAge)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)


        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)

        val rbMale = findViewById<RadioButton>(R.id.rbMale)
        val rbFemale = findViewById<RadioButton>(R.id.rbFemale)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {

            val fullName = etFullName.text.toString().trim()
            val username = etUsername.text.toString().trim()
            val age = etAge.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString() // Password tidak perlu di-trim

            val confirmPassword = etConfirmPassword.text.toString()

            val selectedGender = when {
                rbMale.isChecked -> "Laki-laki"
                rbFemale.isChecked -> "Perempuan"
                else -> "Tidak diketahui"
            }

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || selectedGender == "Tidak diketahui") {
                tampilkanPopupPeringatan("Mohon isi semua data dengan lengkap.")
            } else if (password.isEmpty()) {
                tampilkanPopupPeringatan("Password tidak boleh kosong.")
            } else if (confirmPassword.isEmpty()) {
                tampilkanPopupPeringatan("Konfirmasi password tidak boleh kosong.")
            } else if (password != confirmPassword) {
                tampilkanPopupPeringatan("Password dan Konfirmasi Password tidak cocok!")
            }
            else {
                val intent = Intent(this, HasilActivity::class.java)
                intent.putExtra("name", fullName)
                intent.putExtra("username", username)
                intent.putExtra("age", age)
                intent.putExtra("email", email)
                intent.putExtra("gender", selectedGender)

                startActivity(intent)
                overridePendingTransition(android.R.anim.slide_in_left, android.R.anim.slide_out_right)
            }
        }
    }

    private fun tampilkanPopupPeringatan(pesan: String) {
        AlertDialog.Builder(this)
            .setTitle("Peringatan")
            .setMessage(pesan)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}