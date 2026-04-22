package com.example.zykova_b2_v1

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import com.google.android.material.snackbar.Snackbar

class FierstActivity : AppCompatActivity() {
    private lateinit var shPref: SharedPreferences
    private lateinit var login: EditText
    private lateinit var password: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fierst_activity)

        shPref = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        login = findViewById(R.id.editText)
        password = findViewById(R.id.editText2)
    }

    fun RegistrationWind(view: View) {

        val login = login.text.toString().trim()
        val password = password.text.toString().trim()

        if (login.isEmpty() || password.isEmpty()) {
            Snackbar.make(view, "Введите логин и пароль", Snackbar.LENGTH_LONG)
                .setAction("OK") { }
                .show()
            return
        }

        val savedLogin = shPref.getString("login", "")
        val savedPassword = shPref.getString("password", "")

        if (savedLogin.isNullOrEmpty()) {
            shPref.edit().putString("login", login).apply()
            shPref.edit().putString("password", password).apply()
            startActivity(Intent(this, SecondActivity::class.java))
        }
        else {
            if (login == savedLogin && password == savedPassword) {
                startActivity(Intent(this, SecondActivity::class.java))
            }
            else {
                Snackbar.make(view, "Неверный логин или пароль", Snackbar.LENGTH_LONG)
                    .setAction("OK") { }
                    .show()
            }
        }
    }

}