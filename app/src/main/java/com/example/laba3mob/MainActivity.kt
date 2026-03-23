package com.example.laba3mob

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TipHelper
    private lateinit var tipsList: List<Tip>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewTips)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.isNestedScrollingEnabled = true

        tipsList = TipsInfo.getTipsList(this)

        adapter = TipHelper(tipsList) { tip ->
            openDetailActivity(tip)
        }

        recyclerView.adapter = adapter
    }

    private fun openDetailActivity(tip: Tip) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("EXTRA_DAY", tip.day)
            putExtra("EXTRA_TITLE", tip.title)
            putExtra("EXTRA_DETAIL", tip.detail)
            putExtra("EXTRA_IMAGE", tip.imageId)
        }
        startActivity(intent)
    }
}