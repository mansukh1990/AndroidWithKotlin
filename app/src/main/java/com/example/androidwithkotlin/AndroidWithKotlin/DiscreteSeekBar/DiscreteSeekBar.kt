package com.example.androidwithkotlin.AndroidWithKotlin.DiscreteSeekBar

import android.os.Bundle
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivityDiscreteSeekBarBinding
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class DiscreteSeekBar : AppCompatActivity() {

    private lateinit var binding: ActivityDiscreteSeekBarBinding
    private var progressJob: Job? = null
    private var isRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDiscreteSeekBarBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupDiscreteSeekBar()
        setupButtons()

        binding.textView.text = "Progress: ${binding.discreteSeekBar.progress}"
    }

    private fun setupDiscreteSeekBar() {
        binding.discreteSeekBar.setOnSeekBarChangeListener(object :
            SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                binding.textView.text = "Progress: $progress"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
                if (seekBar != null) {
                    binding.textView.text = "Current Value is ${seekBar.progress}"
                }
            }
        })
    }

    private fun setupButtons() {
        binding.btnStart.setOnClickListener {
            if (isRunning) {
                pauseProgress()
            } else {
                startOrResumeProgress()
            }
        }

        binding.btnStop.setOnClickListener {
            stopAndResetProgress()
        }
    }

    private fun startOrResumeProgress() {
        if (binding.discreteSeekBar.progress >= binding.discreteSeekBar.max) {
            binding.discreteSeekBar.progress = 0
        }

        isRunning = true
        binding.btnStart.text = "Pause"

        progressJob?.cancel()
        progressJob = lifecycleScope.launch {
            while (binding.discreteSeekBar.progress < binding.discreteSeekBar.max) {
                binding.discreteSeekBar.progress += 1
                delay(100)
            }
            isRunning = false
            binding.btnStart.setText(R.string.start)
            Toast.makeText(this@DiscreteSeekBar, getString(R.string.download_completed), Toast.LENGTH_SHORT).show()
        }
    }

    private fun pauseProgress() {
        isRunning = false
        progressJob?.cancel()
        progressJob = null
        binding.btnStart.text = "Resume"
    }

    private fun stopAndResetProgress() {
        pauseProgress()
        binding.discreteSeekBar.progress = 0
        binding.btnStart.setText(R.string.start)
    }

    override fun onDestroy() {
        super.onDestroy()
        pauseProgress()
    }
}