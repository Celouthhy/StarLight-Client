package io.github.celouthhy.starlight

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val minecraftPackage = "com.mojang.minecraftpe"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val status = findViewById<TextView>(R.id.gameStatus)
        val detail = findViewById<TextView>(R.id.gameDetail)
        val launch = findViewById<Button>(R.id.launchButton)

        if (isMinecraftInstalled()) {
            status.text = "Minecraft detected"
            detail.text = "Official package found: $minecraftPackage"
            launch.isEnabled = true
        } else {
            status.text = "Minecraft not detected"
            detail.text = "Install Minecraft from Google Play, then reopen StarLight."
            launch.isEnabled = false
        }

        launch.setOnClickListener { openMinecraft() }
    }

    @Suppress("DEPRECATION")
    private fun isMinecraftInstalled(): Boolean = try {
        packageManager.getPackageInfo(minecraftPackage, 0)
        true
    } catch (_: PackageManager.NameNotFoundException) {
        false
    }

    private fun openMinecraft() {
        val intent = packageManager.getLaunchIntentForPackage(minecraftPackage)
        if (intent == null) {
            Toast.makeText(this, "Minecraft launch activity was not found.", Toast.LENGTH_LONG).show()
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
