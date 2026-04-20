package com.example.truham_sokogardenapp

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class AboutActivity : AppCompatActivity() {
//    declaring the tts variable
    lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//fetching the views by their ids
        val  textView = findViewById<TextView>(R.id.textview)
        val speakbutton = findViewById<Button>(R.id.speakbutton)
//        creating and initialising tts
        tts = TextToSpeech(this){
//            check if ts is available
            if (it == TextToSpeech.SUCCESS){
                tts.language = Locale.US
            }
        }
//        Setting the on click listener
        speakbutton.setOnClickListener {
//             accessing the text in the text view
            val text = textView.text.toString()
//             giving tts the text to speak
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }
//    stopping the tts from speaking when the user exit the app or activity
override fun onDestroy(){
    tts.stop()
    tts.shutdown()
    super.onDestroy()
}
}