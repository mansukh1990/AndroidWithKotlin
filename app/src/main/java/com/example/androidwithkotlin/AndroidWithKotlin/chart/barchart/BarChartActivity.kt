package com.example.androidwithkotlin.AndroidWithKotlin.chart.barchart

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidwithkotlin.R
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.components.YAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry

class BarChartActivity : AppCompatActivity() {

    private lateinit var barChart: BarChart
    private lateinit var barDataSet: BarDataSet
    private lateinit var barEntries: ArrayList<BarEntry>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bar_chart)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Working on DataSet
        barDataSet = BarDataSet(barEntriesList, "Data")

        // Option 2: Set different colors for each bar
        val colors = intArrayOf(
            Color.RED, Color.GREEN, Color.BLUE,
            Color.YELLOW, Color.CYAN, Color.MAGENTA
        )

        // Set the colors for the bars
        barDataSet.colors = colors.toList()

        barDataSet.valueTextSize = 11f

        // Working on BarChart
        barChart = findViewById(R.id.idBarChart)
        val data = BarData(barDataSet)
        barChart.data = data
        barChart.animateY(2000)
        barChart.description.isEnabled = false
        barChart.isDragEnabled = true
        barChart.setVisibleXRangeMaximum(6f)

        // Set bar width
        data.barWidth = 0.15f

        // X-Axis Data
        val xAxis: XAxis = barChart.xAxis
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.granularity = 1f
        xAxis.isGranularityEnabled = true

        // Enable grid lines for X-axis
        xAxis.setDrawGridLines(true)

        // Set grid line color
        xAxis.gridColor = Color.LTGRAY

        // Set grid line width
        xAxis.gridLineWidth = 1f

        // Y-Axis Data
        val leftAxis: YAxis = barChart.axisLeft
        leftAxis.setDrawGridLines(true)
        leftAxis.gridColor = Color.LTGRAY
        leftAxis.gridLineWidth = 1f
        leftAxis.textColor = Color.WHITE

        val rightAxis: YAxis = barChart.axisRight

        // Disable right Y-axis
        rightAxis.isEnabled = false

        barChart.xAxis.axisMinimum = 0f
        barChart.animate()

        // Invalidate the chart to refresh
        barChart.invalidate()

    }

    // ArrayList for the first set of bar entries
    private val barEntriesList: ArrayList<BarEntry>
        get() {
            // Creating a new ArrayList
            barEntries = ArrayList()

            // Adding entries to the ArrayList for the first set
            barEntries.add(BarEntry(1f, 3f))
            barEntries.add(BarEntry(2f, 5f))
            barEntries.add(BarEntry(3f, 7f))
            barEntries.add(BarEntry(4f, 1f))
            barEntries.add(BarEntry(5f, 2f))
            barEntries.add(BarEntry(6f, 6f))

            return barEntries
        }
}