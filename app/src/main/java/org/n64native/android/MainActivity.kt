package org.n64native.android

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private external fun nativeEngineStatus(): String

    companion object {
        init {
            System.loadLibrary("n64native")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(28), dp(20), dp(24))
            setBackgroundColor(Color.rgb(10, 15, 28))
        }

        val scroll = ScrollView(this).apply {
            isFillViewport = true
            addView(root)
        }

        root.addView(label("N64 NATIVE", 13, Color.rgb(90, 190, 255), true))
        root.addView(label("ANDROID", 34, Color.WHITE, true))
        root.addView(label("Una nueva base para llevar proyectos de Nintendo 64 a Android.", 15, Color.LTGRAY))

        val engineStatus = try {
            nativeEngineStatus()
        } catch (error: UnsatisfiedLinkError) {
            "No se pudo cargar la biblioteca nativa: ${error.message}"
        }

        root.addView(sectionTitle("ESTADO DEL MOTOR"))
        root.addView(panel("C++ / JNI", engineStatus))
        root.addView(sectionTitle("PROYECTOS"))

        addProject(root, "F-ZERO X", "Investigación de adaptación nativa", "Proyecto en preparación")
        addProject(root, "SMASH REMIX", "Remix, Extra y Project Galeón", "Investigación técnica pendiente")

        root.addView(sectionTitle("PRÓXIMOS PASOS"))
        root.addView(label("• Integrar una base de código verificable.\n• Preparar controles y salida gráfica Android.\n• Medir rendimiento en ARMv7 y ARM64.", 14, Color.LTGRAY))

        root.addView(label("VERSIÓN 0.2.0 • INFRAESTRUCTURA", 11, Color.rgb(130, 145, 170), true).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(28), 0, 0)
        })

        setContentView(scroll)
    }

    private fun addProject(parent: LinearLayout, name: String, detail: String, status: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            setBackgroundColor(Color.rgb(25, 35, 55))
        }
        card.addView(label(name, 20, Color.WHITE, true))
        card.addView(label(detail, 14, Color.LTGRAY))
        card.addView(label(status, 12, Color.rgb(100, 205, 160), true))
        val button = Button(this).apply {
            text = "Ver estado"
            setOnClickListener {
                Toast.makeText(this@MainActivity, "$name: $status. Aún no es un juego ejecutable.", Toast.LENGTH_LONG).show()
            }
        }
        card.addView(button)
        val params = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) }
        parent.addView(card, params)
    }

    private fun panel(title: String, detail: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(12), dp(14), dp(12))
            setBackgroundColor(Color.rgb(25, 35, 55))
            addView(label(title, 16, Color.WHITE, true))
            addView(label(detail, 13, Color.LTGRAY))
        }
    }

    private fun sectionTitle(value: String): TextView =
        label(value, 13, Color.rgb(90, 190, 255), true).apply {
            setPadding(0, dp(24), 0, dp(10))
        }

    private fun label(value: String, size: Int, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setPadding(0, dp(4), 0, dp(4))
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
