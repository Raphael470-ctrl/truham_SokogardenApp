package com.example.truham_sokogardenapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        retrieving product data that has been passed by the intent from the single item
        val name = intent.getStringExtra("product_name")
        val cost = intent.getIntExtra("product_cost", 0)
//        fetching the name and cost text views by id
        val txtname: TextView = findViewById(R.id.txtproductname)
        val txtcost: TextView = findViewById(R.id.txtproductcost)

        //        updating the text view with the data approved by the intents
        txtname.text=name
        txtcost.text="Ksh $cost"

//        fetching the pay now button
        val btnpay = findViewById<Button>(R.id.pay)
//        fetch the phone no. edit text
        val edtphone = findViewById<EditText>(R.id.phone)
//        setting the onclicklistener to our button
        btnpay.setOnClickListener {
//            seting the mpesa api end point
            val api = "http://raphaeltruham.alwaysdata.net/api/mpesa_payment"
//            adding the phone and post to the params variable
            val params = RequestParams()
            params.put("amount",cost)
              params.put("phone",edtphone.text.toString())
//        using api helper to post data to the mpesa api endpoint
            val helper= ApiHelper(applicationContext)
            helper.post(api, params)

        }

    }
}