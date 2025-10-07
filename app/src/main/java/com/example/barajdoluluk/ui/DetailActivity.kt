package com.example.damtracker.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.damtracker.R
import com.example.damtracker.data.District
import com.example.damtracker.data.Repository
import com.example.damtracker.databinding.ActivityDetailBinding
import com.github.mikephil.charting.components.Description
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter
import com.github.mikephil.charting.utils.ColorTemplate
import com.google.android.material.progressindicator.LinearProgressIndicator

class DetailActivity : AppCompatActivity() {

    private lateinit var b: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(b.root)

        val name = intent.getStringExtra("cityName") ?: ""
        val percent = intent.getIntExtra("percent", 0)
        val history = intent.getFloatArrayExtra("history")?.toList().orEmpty()
        val damNames = intent.getStringArrayExtra("damsNames") ?: emptyArray()
        val damPercs = intent.getIntArrayExtra("damsPerc") ?: IntArray(0)

        b.toolbarDetail.title = name
        b.toolbarDetail.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        b.txtCityTitle.text = name
        b.donut.percent = percent

        setupChart(history)
        fillDams(damNames.toList(), damPercs.toList())

        // İlçeleri listele (varsa)
        val districts = Repository.getDistrictsFor(name)
        fillDistricts(districts)

        // Pasta grafik: ilçeler varsa onlardan, yoksa barajlardan
        val districtItems = districts.map { it.name to it.percent }
        val damItems = damNames.toList().zip(damPercs.toList())
        if (districtItems.isNotEmpty()) {
            b.labelPie.text = "İlçelere Göre Dağılım (%)"
            showPie(districtItems)
        } else if (damItems.isNotEmpty()) {
            b.labelPie.text = "Barajlara Göre Dağılım (%)"
            showPie(damItems)
        } else {
            b.labelPie.isVisible = false
            b.pieChart.isVisible = false
        }
    }

    private fun setupChart(values: List<Float>) {
        val entries = values.mapIndexed { idx, v -> Entry(idx.toFloat(), v) }
        val dataSet = LineDataSet(entries, "Doluluk").apply {
            setDrawCircles(true)
            setDrawValues(false)
            lineWidth = 2.5f
        }
        b.lineChart.data = LineData(dataSet)
        b.lineChart.axisRight.isEnabled = false
        b.lineChart.description = Description().apply { text = "" }
        b.lineChart.legend.isEnabled = false
        b.lineChart.invalidate()
    }

    private fun showPie(items: List<Pair<String, Int>>) {
        val entries = items.filter { it.second > 0 }.map { (label, value) ->
            PieEntry(value.toFloat(), label)
        }
        if (entries.isEmpty()) {
            b.labelPie.isVisible = false
            b.pieChart.isVisible = false
            return
        }

        val dataSet = PieDataSet(entries, "").apply {
            sliceSpace = 2f
            valueTextSize = 11f
            // Renk havuzu
            val colors = mutableListOf<Int>().apply {
                addAll(ColorTemplate.MATERIAL_COLORS.toList())
                addAll(ColorTemplate.COLORFUL_COLORS.toList())
                addAll(ColorTemplate.PASTEL_COLORS.toList())
            }
            this.colors = colors
        }

        val data = PieData(dataSet).apply {
            setValueFormatter(PercentFormatter(b.pieChart))
            setValueTextSize(11f)
        }

        with(b.pieChart) {
            setUsePercentValues(true)
            description = Description().apply { text = "" }
            legend.isEnabled = false
            holeRadius = 60f
            transparentCircleRadius = 64f
            centerText = "${entries.size} dilim"
            this.data = data
            invalidate()
            animateY(700)
        }
    }

    private fun fillDistricts(districts: List<District>) {
        b.labelDistricts.isVisible = districts.isNotEmpty()
        b.districtsContainer.isVisible = districts.isNotEmpty()
        if (districts.isEmpty()) return

        val inflater = LayoutInflater.from(this)
        b.districtsContainer.removeAllViews()

        districts.forEach { d ->
            val row = inflater.inflate(R.layout.item_city, b.districtsContainer, false)
            row.findViewById<TextView>(R.id.txtCity).text = d.name
            row.findViewById<TextView>(R.id.txtPercent).text = "%${d.percent} dolu"
            row.findViewById<LinearProgressIndicator>(R.id.progress).apply {
                max = 100
                setProgressCompat(d.percent, true)
            }
            b.districtsContainer.addView(row)
        }
    }

    private fun fillDams(names: List<String>, percents: List<Int>) {
        val inflater = LayoutInflater.from(this)
        b.damsContainer.removeAllViews()

        names.zip(percents).forEach { (n, p) ->
            val row = inflater.inflate(R.layout.item_city, b.damsContainer, false)
            row.findViewById<TextView>(R.id.txtCity).text = n
            row.findViewById<TextView>(R.id.txtPercent).text = "%$p dolu"
            val progress = row.findViewById<LinearProgressIndicator>(R.id.progress)
            progress.max = 100
            progress.setProgressCompat(p, true)
            b.damsContainer.addView(row)
        }
    }
}
