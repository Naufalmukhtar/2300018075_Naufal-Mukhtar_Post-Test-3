package com.naufal.post_pertemuan3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.naufal.post_pertemuan3.R

class HasilActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hasil)

        val tvResult = findViewById<TextView?>(R.id.tvResult)

        val name = getIntent().getStringExtra("name")
        val username = getIntent().getStringExtra("username")
        val age = getIntent().getStringExtra("age")
        val email = getIntent().getStringExtra("email")
        val gender = getIntent().getStringExtra("gender")

        tvResult.setText(
            "Full Name: " + name + "\n" +
                    "Username: " + username + "\n" +
                    "Age: " + age + "\n" +
                    "Email: " + email + "\n" +
                    "Gender: " + gender
        )
    }
}