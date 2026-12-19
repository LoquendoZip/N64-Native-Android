package org.n64native.android

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    private external fun nativeEngineStatus(): String

    companion object {
        init {
            System.loadLibrary("n64native")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val message = try {
            nativeEngineStatus()
        } catch (error: UnsatisfiedLinkError) {
            "No se pudo cargar la biblioteca nativa: ${error.message}"
        }

        val view = TextView(this).apply {
            text = "N64 Native Android\n\n$message\n\nInfraestructura inicial v0.1.0"
            textSize = 20f
            setPadding(32, 48, 32, 32)
        }
        setContentView(view)
    }
}
