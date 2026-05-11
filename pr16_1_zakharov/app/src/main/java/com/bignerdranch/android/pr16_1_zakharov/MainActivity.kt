package com.bignerdranch.android.pr16_1_zakharov

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var login: EditText
    lateinit var pass: EditText
    lateinit var pref: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        login = findViewById<EditText>(R.id.login)
        pass = findViewById<EditText>(R.id.pass)
    }

    fun handler(v: View) {
        if (v.id == R.id.save) {
            pref = getSharedPreferences("my_prefs",MODE_PRIVATE)
            val edit = pref.edit()
            edit.putString("login", login.text.toString())
            edit.putString("password", pass.text.toString())
            edit.apply()
        }
        if (v.id == R.id.load) {
            pref = getSharedPreferences("my_prefs",MODE_PRIVATE)
            login.setText(pref.getString("login", ""))
            pass.setText(pref.getString("password", ""))
        }
    }

    fun nextLayout(v: View){
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Подтверждение")
        builder.setMessage("Переход на другой экран")

        builder.setPositiveButton("Да"){ _, _ ->
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        builder.setNegativeButton("Нет"){dialog, _->
            dialog.dismiss()
        }
        builder.show()
    }
}