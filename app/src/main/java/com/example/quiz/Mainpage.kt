package com.example.quiz

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.quiz.databinding.ActivityMainpageBinding
import com.example.quiz.databinding.ActivityResultBinding

class Mainpage : AppCompatActivity() {
    lateinit var binding: ActivityMainpageBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainpageBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)

        setContentView(binding.root)
        with(binding){
            Gkbtn.setOnClickListener {
                val intent = Intent(this@Mainpage, PlayActivity::class.java)
                startActivity(intent)
            }
        }

    }
}