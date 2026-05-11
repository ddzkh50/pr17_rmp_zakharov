package com.bignerdranch.android.pr16_1_zakharov

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    lateinit var text: TextView
    lateinit var pref: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_layout)
        text = findViewById<TextView>(R.id.text)
        pref = getSharedPreferences("my_prefs",MODE_PRIVATE)
        text.setText(pref.getString("login", "") + ":" + (pref.getString("password", "")))
    }
}