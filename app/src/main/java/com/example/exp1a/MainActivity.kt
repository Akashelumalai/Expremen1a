package com.example.exp1a

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var fontSize = 18f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainLayout = findViewById<ConstraintLayout>(R.id.main)
        val textViewTitle = findViewById<TextView>(R.id.textViewTitle)
        val btnFontSize = findViewById<MaterialButton>(R.id.btnFontSize)
        val btnFontColor = findViewById<MaterialButton>(R.id.btnFontColor)
        val btnBgColor = findViewById<MaterialButton>(R.id.btnBgColor)

        ViewCompat.setOnApplyWindowInsetsListener(mainLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnFontSize.setOnClickListener {
            fontSize += 2f
            textViewTitle.textSize = fontSize
            Toast.makeText(this, "Font size increased to ${fontSize.toInt()}sp", Toast.LENGTH_SHORT).show()
        }

        btnFontColor.setOnClickListener {
            val randomColor = Color.argb(255, Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
            textViewTitle.setTextColor(randomColor)
            Toast.makeText(this, "Font color changed", Toast.LENGTH_SHORT).show()
        }

        btnBgColor.setOnClickListener {
            val randomColor = Color.argb(255, Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
            mainLayout.setBackgroundColor(randomColor)
            Toast.makeText(this, "Background color changed", Toast.LENGTH_SHORT).show()
        }
    }
}