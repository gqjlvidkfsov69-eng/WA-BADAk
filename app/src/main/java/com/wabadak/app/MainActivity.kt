package com.wabadak.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val bg = Color.rgb(10, 17, 15)
    private val card = Color.rgb(22, 32, 28)
    private val green = Color.rgb(0, 190, 120)
    private val white = Color.WHITE
    private val muted = Color.rgb(160, 177, 168)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showDashboard()
    }

    private fun text(
        value: String,
        size: Float,
        color: Int,
        bold: Boolean = false
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }
    }

    private fun showDashboard() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(22, 35, 22, 20)
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = text("🛡", 35f, green)
        header.addView(logo)

        val heading = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 0, 0, 0)
        }

        heading.addView(text("WA BADAK", 24f, white, true))
        heading.addView(text("WHATSAPP MANAGEMENT", 10f, muted))

        header.addView(heading)
        root.addView(header)

        val welcome = text(
            "\nSelamat Datang!\nKelola WhatsApp kamu dengan lebih mudah.",
            15f, muted
        )
        welcome.setPadding(0, 30, 0, 25)
        root.addView(welcome)

        root.addView(text("LAYANAN UTAMA", 12f, green, true))

        addMenu(root, "🛡  Keamanan WhatsApp",
            "Panduan menjaga keamanan akun")
        addMenu(root, "✓  Verifikasi Meta",
            "Informasi verifikasi resmi Meta")
        addMenu(root, "🤖  Auto Reply",
            "Otomatisasi melalui WhatsApp Business API")
        addMenu(root, "▤  Riwayat Aktivasi",
            "Catatan aktivitas aplikasi")
        addMenu(root, "☎  Cek Nomor",
            "Validasi format nomor WhatsApp")

        val footer = text(
            "\nWA BADAK v1.0\nAplikasi pengelolaan WhatsApp",
            11f, muted
        )
        footer.gravity = Gravity.CENTER
        footer.setPadding(0, 25, 0, 0)
        root.addView(footer)

        setContentView(root)
    }

    private fun addMenu(
        root: LinearLayout,
        title: String,
        description: String
    ) {
        val item = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(card)
            setPadding(18, 17, 18, 17)
            gravity = Gravity.CENTER_VERTICAL
        }

        val titleView = text(title, 16f, white, true)
        val descView = text(description, 12f, muted)

        item.addView(titleView)
        item.addView(descView)

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 12, 0, 0)

        root.addView(item, params)

        item.setOnClickListener {
            Toast.makeText(
                this,
                "$title sedang dalam tahap pengembangan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
