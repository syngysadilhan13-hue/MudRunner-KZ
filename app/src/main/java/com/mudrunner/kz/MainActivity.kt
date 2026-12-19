
package com.mudrunner.kz

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val black = Color.rgb(16, 16, 16)
    private val yellow = Color.rgb(255, 190, 0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = black
        window.navigationBarColor = black

        val scroll = ScrollView(this)
        scroll.setBackgroundColor(black)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 30, 20, 20)

        scroll.addView(layout)
        setContentView(scroll)

        val title = TextView(this)
        title.text = "MUDRUNNER KZ"
        title.textSize = 30f
        title.setTextColor(yellow)
        title.gravity = Gravity.CENTER
        title.setTypeface(null, 1)
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "ANDROID GAME LAUNCHER"
        subtitle.textSize = 13f
        subtitle.setTextColor(Color.WHITE)
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, 10, 0, 30)
        layout.addView(subtitle)

        addButton(layout, "🎮 ОЙЫНДЫ ТАҢДАУ")
        addButton(layout, "📁 EXE ФАЙЛЫН ТАҢДАУ")
        addButton(layout, "▶ ОЙЫНДЫ ІСКЕ ҚОСУ")
        addButton(layout, "⚙ БАПТАУЛАР")

        val info = TextView(this)
        info.text = """
            ҚҰРЫЛҒЫ АҚПАРАТЫ

            Жүйе: Android
            Жоба: MudRunner KZ
            Нұсқа: 1.0

            Windows ойындарын іске қосу
            жүйесі әзірлену үстінде.
        """.trimIndent()

        info.textSize = 16f
        info.setTextColor(Color.WHITE)
        info.setPadding(10, 30, 10, 10)
        layout.addView(info)
    }

    private fun addButton(
        parent: LinearLayout,
        text: String
    ) {
        val button = Button(this)
        button.text = text
        button.textSize = 15f
        button.setTextColor(Color.BLACK)
        button.setBackgroundColor(yellow)

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            60
        )

        params.setMargins(0, 10, 0, 10)
        parent.addView(button, params)

        button.setOnClickListener {
            Toast.makeText(
                this,
                "Бұл бөлім әзірленуде",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
