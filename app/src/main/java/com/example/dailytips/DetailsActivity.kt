package com.example.dailytips

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailsActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val day = intent.getIntExtra("com.example.dailytips.Day", 0)
        val title = intent.getIntExtra("com.example.dailytips.Title", 0)
        val longDescription = intent.getIntExtra("com.example.dailytips.LongDescription", 0)
        val image = intent.getIntExtra("com.example.dailytips.Image", 0)

        findViewById<TextView>(R.id.day).text = getString(R.string.day, day)
        findViewById<TextView>(R.id.title).setText(title)
        findViewById<TextView>(R.id.longDescription).setText(longDescription)
        findViewById<ImageView>(R.id.image).setImageResource(image)
    }
}
