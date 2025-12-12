package com.example.simon

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GameActivity : AppCompatActivity() {
    private lateinit var red: Button
    private lateinit var green: Button
    private lateinit var yellow: Button
    private lateinit var blue: Button
    private lateinit var reset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)
        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
         */

        red = findViewById<Button>(R.id.red)
        green = findViewById<Button>(R.id.green)
        yellow = findViewById<Button>(R.id.yellow)
        blue = findViewById<Button>(R.id.blue)
        reset = findViewById<Button>(R.id.reset)

        red.setOnClickListener { push("Red") }
        green.setOnClickListener { push("Green") }
        yellow.setOnClickListener { push("Yellow") }
        blue.setOnClickListener { push("Blue") }
        reset.setOnClickListener { reset() }

        start()
    }

    fun start() {
        val game = MainActivity.game
        val toast: Toast = Toast.makeText(this, game.getColors(), Toast.LENGTH_LONG)
        toast.show()
    }

    fun push(color: String) {
        val game = MainActivity.game
        if (game.push(color)) {
            if (game.clear()) {
                start()
            }
        } else {
            stop()
        }
    }

    fun reset() {
        val game = MainActivity.game
        game.reset()
        start()
    }

    fun stop() {
        val game = MainActivity.game
        game.setPreferences(this)
        finish()
    }
}