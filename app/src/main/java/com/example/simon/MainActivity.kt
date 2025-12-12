package com.example.simon

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.simon.GameActivity

class MainActivity : AppCompatActivity() {
    private lateinit var best_level: TextView
    private lateinit var button: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
         */

        game = Game(this)
        best_level = findViewById<TextView>(R.id.best_level)
        best_level.text = game.getBestLevel()

        button = findViewById<Button>(R.id.button)
        button.setOnClickListener { play() }

    }

    fun play() {
        val intent: Intent = Intent(this, GameActivity::class.java)
        startActivity(intent)
    }

    override fun onRestart() {
        super.onRestart()
        best_level.text = game.getBestLevel()
    }

    companion object {
        lateinit var game: Game
    }
}