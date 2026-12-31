package com.example.androidwithkotlin.AndroidWithKotlin.chart.linechart


import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidwithkotlin.R
import com.jjoe64.graphview.GraphView
import com.jjoe64.graphview.series.DataPoint
import com.jjoe64.graphview.series.LineGraphSeries


class LineGraphActivity : AppCompatActivity() {

    // creating a variable
    // for our graph view.
    private var graphView: GraphView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_line_graph)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        // on below line we are initializing our graph view.
        graphView = findViewById(R.id.idGraphView);


        // on below line we are adding data to our graph view.
        val series = LineGraphSeries(
            arrayOf( // on below line we are adding
                // each point on our x and y axis.
                DataPoint(0.0, 1.0),
                DataPoint(1.0, 3.0),
                DataPoint(2.0, 4.0),
                DataPoint(3.0, 9.0),
                DataPoint(4.0, 6.0),
                DataPoint(5.0, 3.0),
                DataPoint(6.0, 6.0),
                DataPoint(7.0, 1.0),
                DataPoint(8.0, 2.0)
            )
        )


        // after adding data to our line graph series.
        // on below line we are setting
        // title for our graph view.
        graphView!!.setTitle("My Graph View")


        // on below line we are setting
        // text color to our graph view.
        graphView?.titleColor = R.color.purple_200


        // on below line we are setting
        // our title text size.
        graphView?.titleTextSize = 18f


        // on below line we are adding
        // data series to our graph view.
        graphView?.addSeries(series)
    }
}