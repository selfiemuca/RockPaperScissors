package com.example.rockpaperscissors

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var btnStone: TextView
    private lateinit var btnScissors: TextView
    private lateinit var btnPaper: TextView
    private lateinit var tvOpponent: TextView
    private lateinit var tvResult: TextView
    private lateinit var tvPlayerScore: TextView
    private lateinit var tvPhoneScore: TextView
    private lateinit var btnToRules: Button
    private lateinit var btnToAbout: Button

    private var playerScore = 0
    private var phoneScore = 0

    companion object {
        const val STONE = 0
        const val SCISSORS = 1
        const val PAPER = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnStone = findViewById(R.id.btn_stone)
        btnScissors = findViewById(R.id.btn_scissors)
        btnPaper = findViewById(R.id.btn_paper)
        tvOpponent = findViewById(R.id.tv_opponent)
        tvResult = findViewById(R.id.tv_result)
        tvPlayerScore = findViewById(R.id.tv_player_score)
        tvPhoneScore = findViewById(R.id.tv_phone_score)
        btnToRules = findViewById(R.id.btn_to_rules)
        btnToAbout = findViewById(R.id.btn_to_about)

        btnStone.setOnClickListener { playGame(STONE) }
        btnScissors.setOnClickListener { playGame(SCISSORS) }
        btnPaper.setOnClickListener { playGame(PAPER) }

        btnToRules.setOnClickListener {
            startActivity(Intent(this, RulesActivity::class.java))
        }

        btnToAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

    private fun playGame(playerChoice: Int) {
        val phoneChoice = Random.nextInt(0, 3)
        displayPhoneChoice(phoneChoice)
        val result = getWinner(playerChoice, phoneChoice)
        displayResult(result)
    }

    private fun displayPhoneChoice(choice: Int) {
        val emoji = when (choice) {
            STONE -> "🪨"
            SCISSORS -> "✂️"
            PAPER -> "📄"
            else -> "❓"
        }
        tvOpponent.text = emoji
    }

    private fun getWinner(player: Int, phone: Int): Int {
        if (player == phone) return 0
        return when (player) {
            STONE -> if (phone == SCISSORS) 1 else -1
            SCISSORS -> if (phone == PAPER) 1 else -1
            PAPER -> if (phone == STONE) 1 else -1
            else -> -1
        }
    }

    private fun displayResult(winnerCode: Int) {
        val resultText = when (winnerCode) {
            1 -> {
                playerScore++
                "ПОБЕДА! 🏆"
            }
            -1 -> {
                phoneScore++
                "ПОРАЖЕНИЕ 💀"
            }
            else -> {
                "НИЧЬЯ! 🤝"
            }
        }
        tvResult.text = resultText
        tvPlayerScore.text = playerScore.toString()
        tvPhoneScore.text = phoneScore.toString()
    }
}