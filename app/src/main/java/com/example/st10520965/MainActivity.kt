package com.example.st10520965

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // Declare our variables
    private var randomNumber = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Generate the random number between 1 and 100
        generateNewNumber()

        // 2. Initialize UI elements
        val etGuess = findViewById<EditText>(R.id.etGuess)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        // 3. Set up the button click listener
        btnGuess.setOnClickListener {
            val userGuessString = etGuess.text.toString()

            if (userGuessString.isNotEmpty()) {
                val userGuess = userGuessString.toInt()

                // Compare the guess to the random number
                when {
                    userGuess < randomNumber -> {
                        tvMessage.text = "Higher! Try a bigger number."
                    }
                    userGuess > randomNumber -> {
                        tvMessage.text = "Lower! Try a smaller number."
                    }
                    else -> {
                        tvMessage.text = "Correct! You got it! 🎉"
                    }
                }
            } else {
                tvMessage.text = "Please enter a number first."
            }

            // Clear the input for the next guess
            etGuess.text.clear()
        }
    }

    private fun generateNewNumber() {
        randomNumber = Random.nextInt(1, 101)
    }
}
