package com.example.dailytips

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tipsList = List(30) { i ->
            Tip(
                day = i + 1,
                title = resources.getIdentifier("tip${i + 1}_title", "string", packageName),
                shortDescription = resources.getIdentifier("tip${i + 1}_short_description", "string", packageName),
                longDescription = resources.getIdentifier("tip${i + 1}_long_description", "string", packageName),
                image = resources.getIdentifier("tip${i + 1}_image", "drawable", packageName),
            )
        }
        val adapter = TipAdapter(tipsList) { tip ->
            showDetails(tip)
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun showDetails(tip: Tip) {
        val intent = Intent(this, DetailsActivity::class.java).apply {
            putExtra("com.example.dailytips.Day", tip.day)
            putExtra("com.example.dailytips.Title", tip.title)
            putExtra("com.example.dailytips.LongDescription", tip.longDescription)
            putExtra("com.example.dailytips.Image", tip.image)
        }
        startActivity(intent)
    }
}
