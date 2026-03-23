package com.example.laba3mob

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar: MaterialToolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.detail_toolbar_title)

        toolbar.setNavigationOnClickListener {
            finish()
        }

        val day = intent.getIntExtra("EXTRA_DAY", 1)
        val title = intent.getStringExtra("EXTRA_TITLE") ?: ""
        val detail = intent.getStringExtra("EXTRA_DETAIL") ?: ""
        val imageResId = intent.getIntExtra("EXTRA_IMAGE", 0)

        findViewById<TextView>(R.id.DetailDay).text = getString(R.string.day_format, day)
        findViewById<TextView>(R.id.DetailTitle).text = title
        findViewById<TextView>(R.id.DetailText).text = detail
        findViewById<ImageView>(R.id.DetailImage).setImageResource(imageResId)
    }
}