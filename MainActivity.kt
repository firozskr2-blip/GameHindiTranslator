package com.gamehinditranslator

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private val captureRequest = 4102
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 24)
        }
        val title = TextView(this).apply {
            text = "Game Hindi Translator"
            textSize = 25f
        }
        status = TextView(this).apply {
            text = "Game ke screen text ko Hindi mein translate karein."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        }
        val start = Button(this).apply {
            text = "START TRANSLATION"
            setOnClickListener { prepareAndStart() }
        }
        val stop = Button(this).apply {
            text = "STOP"
            setOnClickListener {
                stopService(Intent(this@MainActivity, TranslatorService::class.java))
                status.text = "Translator band hai."
            }
        }
        val note = TextView(this).apply {
            text = "Start karne par Android screen-capture permission maangega. Game chala kar is app par wapas aao aur START dabao. Overlay permission bhi allow karni hogi."
            textSize = 14f
            setPadding(0, 20, 0, 0)
        }
        layout.addView(title)
        layout.addView(status)
        layout.addView(start)
        layout.addView(stop)
        layout.addView(note)
        setContentView(layout)
    }

    private fun prepareAndStart() {
        if (!Settings.canDrawOverlays(this)) {
            status.text = "Pehle overlay permission allow karein."
            val i = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))
            startActivity(i)
            return
        }
        val manager = getSystemService(Context.MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
        startActivityForResult(manager.createScreenCaptureIntent(), captureRequest)
    }

    @Deprecated("Deprecated by Android but retained for broad device compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == captureRequest && resultCode == Activity.RESULT_OK && data != null) {
            val service = Intent(this, TranslatorService::class.java).apply {
                putExtra(TranslatorService.EXTRA_RESULT_CODE, resultCode)
                putExtra(TranslatorService.EXTRA_RESULT_DATA, data)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(service)
            else startService(service)
            status.text = "Translator chal raha hai. Game par switch karein."
            Toast.makeText(this, "Screen translation started", Toast.LENGTH_SHORT).show()
        } else {
            status.text = "Screen capture permission nahi mili."
        }
    }
}
