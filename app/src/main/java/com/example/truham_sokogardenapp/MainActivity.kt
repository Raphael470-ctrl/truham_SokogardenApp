package com.example.truham_sokogardenapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signup =findViewById< Button>(R.id.SignUp)
        signup.setOnClickListener{
            val intent = Intent(applicationContext, Signup::class.java)
            startActivity(intent)
        }

        val signin = findViewById<Button>(R.id.SignIn)
        signin.setOnClickListener {
            val intent = Intent(applicationContext, Signin::class.java)
            startActivity(intent)
        }
        val btnspeak = findViewById<Button>(R.id.about)
        btnspeak.setOnClickListener {
            val intent = Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }
        val speechText = findViewById<Button>(R.id.speechtext)
        speechText.setOnClickListener {
            val intent = Intent(applicationContext, SpeechToTextActivity::class.java)
            startActivity(intent)
        }


//        fetching the recycler view and progress bar using their id
        val progressbar = findViewById<ProgressBar>(R.id.progressbar)
        val recyclerview = findViewById<RecyclerView>(R.id.recyclerview)

//        setting the api end point
        val api = "http://florencemacharia.alwaysdata.net/api/get_product_details"
//        fetching the products using the  api helper
        val helper = ApiHelper(applicationContext)
        helper.loadProducts(api, recyclerview, progressbar)
    }
}