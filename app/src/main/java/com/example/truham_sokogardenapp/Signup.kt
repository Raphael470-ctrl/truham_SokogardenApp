package com.example.truham_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetching views by id
        val username = findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val phone = findViewById<EditText>(R.id.phone)
        val password = findViewById<EditText>(R.id.password)
        val signup = findViewById<Button>(R.id.SignUp)
//        setting the on click listener on sing up button
        signup.setOnClickListener {
//            setting end point api
            val api = "https://raphaeltruham.alwaysdata.net/api/signup"
//            attaching user inputs to the params variable
            val params = RequestParams()
            params.put("username", username)
            params.put("email", email)
            params.put("phone", phone)
            params.put("password", password)
//            posting the params to the database
            val helper = ApiHelper(applicationContext)
            helper.post(api, params)
        }
    }
}