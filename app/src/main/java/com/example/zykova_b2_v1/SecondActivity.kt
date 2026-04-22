package com.example.zykova_b2_v1

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)
    }

    fun Calculate(view: View) {
        val editData = findViewById<EditText>(R.id.editText2)
        val input = editData.text.toString()
        val result = input.toDoubleOrNull() ?: 0.0

        val spinner = findViewById<Spinner>(R.id.spinner)
        val figureName = spinner.selectedItem.toString()

        val intent = Intent(this, FierdActivity::class.java)
        intent.putExtra("figureName", figureName)
        intent.putExtra("result", result.toString())
        startActivity(intent);
    }
}