package io.github.celouthhy.starlight

import android.app.Activity
import android.app.AlertDialog
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import java.io.File

class MainActivity : Activity() {
    private val minecraftPackage = PackageDiscovery.MINECRAFT_PACKAGE

    private lateinit var status: TextView
    private lateinit var detail: TextView
    private lateinit var diagnostics: TextView
    private lateinit var runtimeState: TextView
    private lateinit var launch: Button

    private lateinit var selectedProfileText: TextView
    private lateinit var profileListContainer: LinearLayout
    private lateinit var createProfileButton: Button
    private lateinit var renameProfileButton: Button
    private lateinit var deleteProfileButton: Button

    private lateinit var profileManager: ProfileManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)
        setContentView(R.layout.activity_main)

        status = findViewById(R.id.gameStatus)
        detail = findViewById(R.id.gameDetail)
        diagnostics = findViewById(R.id.gameDiagnostics)
        runtimeState = findViewById(R.id.runtimeState)
        launch = findViewById(R.id.launchButton)

        selectedProfileText = findViewById(R.id.selectedProfileText)
        profileListContainer = findViewById(R.id.profileListContainer)
        createProfileButton = findViewById(R.id.createProfileButton)
        renameProfileButton = findViewById(R.id.renameProfileButton)
        deleteProfileButton = findViewById(R.id.deleteProfileButton)

        profileManager = ProfileManager(File(filesDir, "starlight_profiles"))

        applySystemBarInsets()
        launch.setOnClickListener { openMinecraft() }
        createProfileButton.setOnClickListener { showCreateProfileDialog() }
        renameProfileButton.setOnClickListener { showRenameProfileDialog() }
        deleteProfileButton.setOnClickListener { showDeleteProfileDialog() }
    }

    override fun onResume() {
        super.onResume()
        refreshMinecraftStatus()
        refreshProfiles()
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
        when (val result = PackageDiscovery.inspect(packageManager, minecraftPackage)) {
            is DiscoveryResult.Found -> {
                val info = result.info
                status.text = "Minecraft detected"
                detail.text = "Package: ${info.packageName}"
                diagnostics.text = buildString {
                    append("Version: ").append(info.displayVersion()).append('\n')
                    append("ABI: ").append(info.displayAbiSummary()).append('\n')
                    append("Signature: ").append(info.displaySignatureSummary())
                }
                runtimeState.text = "Runtime: Detected only (not hosted · native client inactive)"
                launch.isEnabled = true
            }
            is DiscoveryResult.NotInstalled -> {
                status.text = "Minecraft not detected"
                detail.text = "Install Minecraft from Google Play, then return to StarLight."
                diagnostics.text = "Package: ${result.packageName} not found\nABI: —\nSignature: —"
                runtimeState.text = "Runtime: Not hosted · Native client inactive"
                launch.isEnabled = false
            }
            is DiscoveryResult.Error -> {
                status.text = "Package lookup error"
                detail.text = "Could not inspect ${result.packageName}."
                diagnostics.text = "Error: ${result.message}"
                runtimeState.text = "Runtime: Not hosted · Native client inactive"
                launch.isEnabled = false
            }
        }
    }

    private fun refreshProfiles() {
        val profiles = profileManager.list()
        val selected = profileManager.getSelected()

        if (selected != null) {
            selectedProfileText.text = "Selected: ${selected.name}"
        } else {
            selectedProfileText.text = "No StarLight profile yet"
        }

        renameProfileButton.isEnabled = selected != null
        deleteProfileButton.isEnabled = selected != null

        profileListContainer.removeAllViews()
        for (profile in profiles) {
            val isSelected = profile.id == selected?.id
            val row = TextView(this).apply {
                text = if (isSelected) "● ${profile.name}" else "○ ${profile.name}"
                textSize = 14f
                setTextColor(Color.parseColor(if (isSelected) "#43D9C2" else "#F1F7F6"))
                setPadding(16, 12, 16, 12)
                setBackgroundColor(Color.parseColor(if (isSelected) "#10191C" else "#00000000"))
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply { topMargin = 4 }
                setOnClickListener {
                    when (val res = profileManager.select(profile.id)) {
                        is ProfileResult.Success -> refreshProfiles()
                        is ProfileResult.Failure -> toast(res.message)
                    }
                }
            }
            profileListContainer.addView(row)
        }
    }

    private fun showCreateProfileDialog() {
        val input = EditText(this).apply {
            hint = "Profile name"
            inputType = InputType.TYPE_CLASS_TEXT
        }
        AlertDialog.Builder(this)
            .setTitle("Create StarLight profile")
            .setMessage("Stores StarLight configuration only. Does not create a separate Minecraft installation or world.")
            .setView(input)
            .setPositiveButton("Create") { _, _ ->
                when (val res = profileManager.create(input.text.toString())) {
                    is ProfileResult.Success -> {
                        toast("Created profile \"${res.value.name}\"")
                        refreshProfiles()
                    }
                    is ProfileResult.Failure -> toast(res.message)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showRenameProfileDialog() {
        val selected = profileManager.getSelected() ?: return
        val input = EditText(this).apply {
            setText(selected.name)
            inputType = InputType.TYPE_CLASS_TEXT
        }
        AlertDialog.Builder(this)
            .setTitle("Rename profile")
            .setView(input)
            .setPositiveButton("Rename") { _, _ ->
                when (val res = profileManager.rename(selected.id, input.text.toString())) {
                    is ProfileResult.Success -> {
                        toast("Renamed to \"${res.value.name}\"")
                        refreshProfiles()
                    }
                    is ProfileResult.Failure -> toast(res.message)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showDeleteProfileDialog() {
        val selected = profileManager.getSelected() ?: return
        AlertDialog.Builder(this)
            .setTitle("Delete \"${selected.name}\"?")
            .setMessage("This removes only this StarLight profile's data. Minecraft, worlds, and app data will not be affected.")
            .setPositiveButton("Delete") { _, _ ->
                when (val res = profileManager.delete(selected.id)) {
                    is ProfileResult.Success -> {
                        toast("Deleted profile \"${selected.name}\"")
                        refreshProfiles()
                    }
                    is ProfileResult.Failure -> toast(res.message)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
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

    private fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
