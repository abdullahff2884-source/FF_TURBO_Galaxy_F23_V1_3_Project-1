package com.ffturbo.app

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.BatteryManager
import android.os.Bundle
import android.os.Build
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.graphics.Color

class MainActivity : Activity() {
    private lateinit var info: TextView
    private val packages = listOf("com.dts.freefireth", "com.dts.freefiremax")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        buildScreen()
        refreshInfo()
    }

    private fun buildScreen() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
            setBackgroundColor(Color.rgb(12, 16, 28))
        }
        val title = TextView(this).apply {
            text = "FF TURBO"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }
        val version = TextView(this).apply {
            text = "GALAXY F23 EDITION  •  V1.3"
            textSize = 13f
            setTextColor(Color.rgb(80, 220, 180))
            gravity = Gravity.CENTER
            setPadding(0, 4, 0, 24)
        }
        info = TextView(this).apply {
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(16, 20, 16, 20)
            setBackgroundColor(Color.rgb(27, 35, 52))
        }
        val launch = makeButton("LAUNCH FREE FIRE") { launchGame() }
        val refresh = makeButton("REFRESH DEVICE STATUS") { refreshInfo() }
        val display = makeButton("DISPLAY SETTINGS") {
            startActivity(Intent(android.provider.Settings.ACTION_DISPLAY_SETTINGS))
        }
        val battery = makeButton("BATTERY SETTINGS") {
            startActivity(Intent(android.provider.Settings.ACTION_BATTERY_SAVER_SETTINGS))
        }
        root.addView(title)
        root.addView(version)
        root.addView(info, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(launch)
        root.addView(refresh)
        root.addView(display)
        root.addView(battery)
        val note = TextView(this).apply {
            text = "Safe companion tools. Actual game FPS and performance depend on device, game support and temperature."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(4, 16, 4, 0)
            gravity = Gravity.CENTER
        }
        root.addView(note)
        setContentView(root)
    }

    private fun makeButton(label: String, action: () -> Unit): Button =
        Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener { action() }
        }

    private fun launchGame() {
        for (pkg in packages) {
            val intent = packageManager.getLaunchIntentForPackage(pkg)
            if (intent != null) {
                startActivity(intent)
                return
            }
        }
        Toast.makeText(this, "Free Fire / Free Fire MAX পাওয়া যায়নি। গেমটি ইনস্টল আছে কি না দেখুন।", Toast.LENGTH_LONG).show()
    }

    private fun refreshInfo() {
        val am = getSystemService(Context.ACTIVITY_SERVICE) as android.app.ActivityManager
        val mem = android.app.ActivityManager.MemoryInfo()
        am.getMemoryInfo(mem)
        val totalMb = mem.totalMem / (1024 * 1024)
        val availMb = mem.availMem / (1024 * 1024)
        val usedMb = totalMb - availMb

        val bm = getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val tempTenths = try {
            val batteryIntent = registerReceiver(null, android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED))
            batteryIntent?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
        } catch (_: Exception) { -1 }
        val temp = if (tempTenths >= 0) "%.1f°C".format(tempTenths / 10f) else "Unavailable"

        val wm = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val hz = if (Build.VERSION.SDK_INT >= 30) display?.refreshRate ?: 0f else wm.defaultDisplay.refreshRate
        val net = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val active = net.activeNetwork
        val caps = if (active != null) net.getNetworkCapabilities(active) else null
        val network = when {
            caps == null -> "Offline"
            caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi‑Fi"
            caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "Mobile data"
            else -> "Connected"
        }
        info.text = "DEVICE STATUS\n\nRAM used: $usedMb MB / $totalMb MB\nRAM available: $availMb MB\nBattery temperature: $temp\nDisplay refresh rate: ${"%.0f".format(hz)} Hz\nNetwork: $network\n\nNote: Android does not expose reliable real-time FPS/GPU usage to an ordinary app."
    }
}
