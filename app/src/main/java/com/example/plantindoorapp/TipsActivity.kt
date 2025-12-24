package com.example.plantindoorapp

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TipsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tips)

        // Astuce 1
        val btnTip1 = findViewById<LinearLayout>(R.id.btnTip1)
        val tvTip1Content = findViewById<TextView>(R.id.tvTip1Content)
        val tvTip1Arrow = findViewById<TextView>(R.id.tvTip1Arrow)

        btnTip1.setOnClickListener {
            toggle(tvTip1Content, tvTip1Arrow)
        }

        // Astuce 2
        val btnTip2 = findViewById<LinearLayout>(R.id.btnTip2)
        val tvTip2Content = findViewById<TextView>(R.id.tvTip2Content)
        val tvTip2Arrow = findViewById<TextView>(R.id.tvTip2Arrow)

        btnTip2.setOnClickListener {
            toggle(tvTip2Content, tvTip2Arrow)
        }

        // FAQ 1
        val btnFaq1 = findViewById<LinearLayout>(R.id.btnFaq1)
        val tvFaq1Content = findViewById<TextView>(R.id.tvFaq1Content)
        val tvFaq1Arrow = findViewById<TextView>(R.id.tvFaq1Arrow)

        btnFaq1.setOnClickListener {
            toggle(tvFaq1Content, tvFaq1Arrow)
        }

        // FAQ 2
        val btnFaq2 = findViewById<LinearLayout>(R.id.btnFaq2)
        val tvFaq2Content = findViewById<TextView>(R.id.tvFaq2Content)
        val tvFaq2Arrow = findViewById<TextView>(R.id.tvFaq2Arrow)

        btnFaq2.setOnClickListener {
            toggle(tvFaq2Content, tvFaq2Arrow)
        }
    }

    private fun toggle(content: View, arrow: TextView) {
        if (content.visibility == View.GONE) {
            content.visibility = View.VISIBLE
            arrow.text = "▲"
        } else {
            content.visibility = View.GONE
            arrow.text = "▼"
        }
    }
}
