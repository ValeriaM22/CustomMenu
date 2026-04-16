package com.example.custommenu

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import androidx.core.graphics.toColorInt

class CustomViewMenu @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    var tituloMenu: String = "Mi Menu"
    private var colorFondo = "#4A90E2".toColorInt()

    private val paintFondo = Paint().apply {
        isAntiAlias = true
    }

    private val paintTexto = Paint().apply {
        color = Color.WHITE
        textSize = 50f
        textAlign = Paint.Align.CENTER
        isAntiAlias = true
    }


    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        paintFondo.color = colorFondo

        canvas.drawRoundRect(
            0f,
            0f,
            width.toFloat(),
            height.toFloat(),
            25f,
            25f,
            paintFondo
        )

        canvas.drawText(
            tituloMenu,
            (width / 2).toFloat(),
            (height / 2).toFloat() + 15f,
            paintTexto
        )
    }


    override fun onTouchEvent(event: MotionEvent?): Boolean {
        if (event?.action == MotionEvent.ACTION_DOWN) {
            performClick()
            iniciarTareaDelChef()
            return true
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    private fun iniciarTareaDelChef() {
        Thread {
            Thread.sleep(3000)

            post {
                colorFondo = "#50E3C2".toColorInt()
                tituloMenu = "Tarea Lista"
                invalidate()
            }
        }.start()
    }
}