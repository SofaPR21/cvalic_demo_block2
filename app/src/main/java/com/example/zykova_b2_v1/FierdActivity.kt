package com.example.zykova_b2_v1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText

class FierdActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.fierd_activity)

        val figureName = intent.getStringExtra("figureName")
        val result = intent.getStringExtra("result")

        val editFigure = findViewById<EditText>(R.id.editText)
        val editResult = findViewById<EditText>(R.id.editText2)

        editFigure.setText(figureName)
        editResult.setText(result)
    }

    fun Registration(view: View) {
        val intent = Intent(this, FierstActivity::class.java)
        startActivity(intent);
    }

}