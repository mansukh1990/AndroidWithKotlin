package com.example.androidwithkotlin.AndroidWithKotlin.chart.groupbarchart

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidwithkotlin.R
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter

class GroupBarChartActivity : AppCompatActivity() {

    private lateinit var barChart: BarChart
    private lateinit var barDataSet1: BarDataSet
    private lateinit var barDataSet2: BarDataSet
    private lateinit var barEntries: ArrayList<BarEntry>

    private val days = arrayOf("Sunday", "Monday", "Tuesday", "Thursday", "Friday", "Saturday")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_group_bar_chart)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        barChart = findViewById(R.id.idBarChart)

        barDataSet1 = BarDataSet(getBarEntriesOne(), "First Set")
        barDataSet1.color = resources.getColor(R.color.green, theme)
        barDataSet2 = BarDataSet(getBarEntriesTwo(), "Second Set")
        barDataSet2.color = Color.BLUE

        val data = BarData(barDataSet1, barDataSet2)

        barDataSet1.valueTextSize = 12f
        barDataSet2.valueTextSize = 12f

        barChart.data = data
        barChart.description.isEnabled = false

        val xAxis: XAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(days)
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.isGranularityEnabled = true
        xAxis.setCenterAxisLabels(true)

        barChart.isDragEnabled = true
        barChart.setVisibleXRangeMaximum(3f)

        // Group bar spacing configuration
        val groupSpace = 0.3f
        val barSpace = 0.05f
        data.barWidth = 0.3f

        xAxis.axisMinimum = 0f
        xAxis.axisMaximum = 0f + data.getGroupWidth(groupSpace, barSpace) * days.size

        barChart.animate()
        barChart.groupBars(0f, groupSpace, barSpace)
        barChart.invalidate()
    }

    private fun getBarEntriesOne(): ArrayList<BarEntry> {
        barEntries = ArrayList()
        barEntries.add(BarEntry(0f, 4f))
        barEntries.add(BarEntry(1f, 6f))
        barEntries.add(BarEntry(2f, 8f))
        barEntries.add(BarEntry(3f, 2f))
        barEntries.add(BarEntry(4f, 4f))
        barEntries.add(BarEntry(5f, 1f))
        return barEntries
    }

    private fun getBarEntriesTwo(): ArrayList<BarEntry> {
        barEntries = ArrayList()
        barEntries.add(BarEntry(0f, 8f))
        barEntries.add(BarEntry(1f, 12f))
        barEntries.add(BarEntry(2f, 4f))
        barEntries.add(BarEntry(3f, 1f))
        barEntries.add(BarEntry(4f, 7f))
        barEntries.add(BarEntry(5f, 3f))
        return barEntries
    }
}
