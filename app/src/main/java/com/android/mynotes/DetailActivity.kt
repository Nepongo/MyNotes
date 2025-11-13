package com.android.mynotes

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val title = intent.getStringExtra("title")
        val content = intent.getStringExtra("content")
        val priority = intent.getStringExtra("priority")

        val titleTextView = findViewById<TextView>(R.id.text_view_title_detail)
        val contentTextView = findViewById<TextView>(R.id.text_view_content_detail)
        val priorityTextView = findViewById<TextView>(R.id.text_view_priority_detail)

        titleTextView.text = title
        contentTextView.text = content
        priorityTextView.text = priority
    }
}
