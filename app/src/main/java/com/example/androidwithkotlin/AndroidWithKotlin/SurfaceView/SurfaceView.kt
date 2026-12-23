package com.example.androidwithkotlin.AndroidWithKotlin.SurfaceView

import android.Manifest.permission.CAMERA
import android.Manifest.permission.WRITE_EXTERNAL_STORAGE
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.androidwithkotlin.R
import com.example.androidwithkotlin.databinding.ActivitySurfaceViewBinding
import java.io.File

class SurfaceView : AppCompatActivity() {

    private lateinit var binding: ActivitySurfaceViewBinding
    private var imageCapture: ImageCapture? = null

    private val neededPermissions = if (Build.VERSION.SDK_INT <= Build.VERSION_CODES.P) {
        arrayOf(CAMERA, WRITE_EXTERNAL_STORAGE)
    } else {
        arrayOf(CAMERA)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySurfaceViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val result = checkPermission()
        if (result) {
            setupCameraView()
        }
    }

    private fun setupCameraView() {
        binding.startBtn.visibility = View.VISIBLE
        binding.previewView.visibility = View.VISIBLE

        setBtnClick()
        startCamera()
    }

    private fun setBtnClick() {
        binding.startBtn.setOnClickListener {
            captureImage()
        }
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()

            val preview = Preview.Builder().build().also {
                it.surfaceProvider = binding.previewView.surfaceProvider
            }

            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    this,
                    cameraSelector,
                    preview,
                    imageCapture
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun captureImage() {
        val imageCapture = imageCapture ?: return

        val fileName = "MANSUKHTUTORIAL_" + System.currentTimeMillis() + ".jpg"
        val file = File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES),
            fileName
        )
        val outputOptions = ImageCapture.OutputFileOptions.Builder(file).build()

        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
                    Toast.makeText(
                        this@SurfaceView,
                        "Picture Saved : ${file.name}",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                override fun onError(exception: ImageCaptureException) {
                    Toast.makeText(
                        this@SurfaceView,
                        "Failed to save picture: ${exception.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }

    private fun checkPermission(): Boolean {
        val permissionNotGranted = ArrayList<String>()
        for (permission in neededPermissions) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    permission
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                permissionNotGranted.add(permission)
            }
        }
        if (permissionNotGranted.isNotEmpty()) {
            var shouldShowAlert = false
            for (permission in permissionNotGranted) {
                if (ActivityCompat.shouldShowRequestPermissionRationale(this, permission)) {
                    shouldShowAlert = true
                }
            }
            val permissions = permissionNotGranted.toTypedArray()
            if (shouldShowAlert) {
                showPermissionAlert(permissions)
            } else {
                requestPermissions(permissions)
            }
            return false
        }
        return true
    }

    private fun showPermissionAlert(permissions: Array<String>) {
        AlertDialog.Builder(this)
            .setCancelable(true)
            .setTitle(R.string.permission_required)
            .setMessage(R.string.permission_message)
            .setPositiveButton(R.string.yes) { _, _ ->
                requestPermissions(permissions)
            }
            .create()
            .show()
    }

    private fun requestPermissions(permissions: Array<String>) {
        ActivityCompat.requestPermissions(this, permissions, REQUEST_CODE)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        when (requestCode) {
            REQUEST_CODE -> {
                for (result in grantResults) {
                    if (result == PackageManager.PERMISSION_DENIED) {
                        Toast.makeText(this, R.string.permission_warning, Toast.LENGTH_SHORT).show()
                        binding.showPermissionMsg.visibility = View.VISIBLE
                        return
                    }
                }
                setupCameraView()
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
    }

    companion object {
        private const val REQUEST_CODE = 100
    }
}
