package io.github.celouthhy.starlight

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : Activity() {
    private val minecraftPackage = "com.mojang.minecraftpe"

    private lateinit var status: TextView
    private lateinit var detail: TextView
    private lateinit var launch: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_main)

        status = findViewById(R.id.gameStatus)
        detail = findViewById(R.id.gameDetail)
        launch = findViewById(R.id.launchButton)

        applySystemBarInsets()
        launch.setOnClickListener { openMinecraft() }
    }

    override fun onResume() {
        super.onResume()
        refreshMinecraftStatus()
    }

    private fun applySystemBarInsets() {
        val root = findViewById<android.view.View>(R.id.rootContainer)
        val initialLeft = root.paddingLeft
        val initialTop = root.paddingTop
        val initialRight = root.paddingRight
        val initialBottom = root.paddingBottom

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, windowInsets ->
            val systemBars = windowInsets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            view.setPadding(
                initialLeft + systemBars.left,
                initialTop + systemBars.top,
                initialRight + systemBars.right,
                initialBottom + systemBars.bottom
            )
            windowInsets
        }
        ViewCompat.requestApplyInsets(root)
    }

    private fun refreshMinecraftStatus() {
        if (isMinecraftPackageInstalled()) {
            status.text = "Minecraft package found"
            detail.text = "Package: $minecraftPackage"
            launch.isEnabled = true
        } else {
            status.text = "Minecraft not detected"
            detail.text = "Install Minecraft, then return to StarLight."
            launch.isEnabled = false
        }
    }

    @Suppress("DEPRECATION")
    private fun isMinecraftPackageInstalled(): Boolean = try {
        packageManager.getPackageInfo(minecraftPackage, 0)
        true
    } catch (_: PackageManager.NameNotFoundException) {
        false
    }

    private fun openMinecraft() {
        val intent = packageManager.getLaunchIntentForPackage(minecraftPackage)
        if (intent == null) {
            Toast.makeText(this, "Minecraft launch activity was not found.", Toast.LENGTH_LONG).show()
            refreshMinecraftStatus()
            return
        }
        try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, "Could not open Minecraft.", Toast.LENGTH_LONG).show()
        }
    }
}
