package com.example.damtracker.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.damtracker.data.Repository
import com.example.damtracker.databinding.ActivityMainBinding
import com.example.damtracker.data.City

class MainActivity : AppCompatActivity() {
    private lateinit var b: ActivityMainBinding
    private val adapter = CityAdapter { openDetail(it) }
    private val all = Repository.loadCities()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.toolbar.title = "Şehir Seç"
        b.recycler.layoutManager = LinearLayoutManager(this)
        b.recycler.adapter = adapter
        adapter.submitList(all)

        b.searchInput.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {}
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val q = s?.toString()?.trim()?.lowercase().orEmpty()
                adapter.submitList(
                    if (q.isEmpty()) all else all.filter { it.name.lowercase().contains(q) }
                )
            }
        })
    }

    private fun openDetail(city: City) {
        val i = Intent(this, DetailActivity::class.java).apply {
            putExtra("cityName", city.name)
            putExtra("percent", city.percent)
            putExtra("history", city.history.toFloatArray())
            putExtra("damsNames", city.dams.map { it.name }.toTypedArray())
            putExtra("damsPerc", city.dams.map { it.percent }.toIntArray())
        }
        startActivity(i)
    }
}
