package com.example.meuquartoapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.meuquartoapp.R.id.button

class MainActivity2 : AppCompatActivity() {
    private val TAG = "CicloDeVida"
    override fun onCreate(savedInstanceState: Bundle?) {




        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val bt : Button = findViewById(button)
        bt.setOnClickListener {
            finish()

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }
    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart - MainActivity2 - Joao Marcos Oliveira")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume - MainActivity2 - Joao Marcos Oliveira")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause - MainActivity2 - Joao Marcos Oliveira")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop - MainActivity2 - Joao Marcos Oliveira")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy - MainActivity2 - Joao Marcos Oliveira")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart - MainActivity2 - Joao Marcos Oliveira")
    }
}