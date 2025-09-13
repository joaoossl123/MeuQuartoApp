package com.example.meuquartoapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button

import com.example.meuquartoapp.R.id.button1

class MainActivity : AppCompatActivity() {

    private val TAG = "CicloDeVida"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate - MainActivity - Joao marcos Oliveira")

        val bt : Button = findViewById(R.id.button1)
        bt.setOnClickListener {
            val i = Intent(this, MainActivity2::class.java)
            startActivity(i)
        }

        val bt2 : Button = findViewById(R.id.button2)
        bt2.setOnClickListener {
            finish()
        }

    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart - MainActivity - Joao Marcos Oliveira")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume - MainActivity - Joao Marcos Oliveira")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause - MainActivity- Joao Marcos Oliveira")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop - MainActivity- Joao Marcos Oliveira")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy - MainActivity- Joao Marcos Oliveira")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart - MainActivity- Joao Marcos Oliveira")
    }
}
