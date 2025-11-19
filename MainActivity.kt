package com.example.ca

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    lateinit var tv1: TextView
    lateinit var et1: EditText
    lateinit var b: Button
    lateinit var et2: EditText
    lateinit var et3: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        tv1 = findViewById(R.id.tv1)
        et1 = findViewById(R.id.et1)
        b = findViewById(R.id.bn1)
        et2 = findViewById(R.id.et3)
        et3 = findViewById(R.id.et4)

        b.setOnClickListener {
            tv1.text=et1.text.toString()

            val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val issueDate = sdf.parse(et2.text.toString())
            val returnDate = sdf.parse(et3.text.toString())
            val diff = (returnDate.time - issueDate.time) / (1000 * 60 * 60 * 24)

            if( diff > 10){
                Toast.makeText(this,"There is fine",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(this,"No fine",Toast.LENGTH_SHORT).show()
            }
        }
    }
}
