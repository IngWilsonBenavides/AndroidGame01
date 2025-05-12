package com.w1ll1x.android_ld22.level.levelgen

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View
import java.util.Random

class NoiseMap(context: Context, val w: Int, val h: Int) : View(context) {

    var values: DoubleArray = DoubleArray(w * h)
    private val paint = Paint()

    init {
        // Inicializar el mapa de ruido
        val random = Random()

        var stepSize = w
        do {
            val halfStep = stepSize / 2
            for (y in 0 until w step stepSize) {
                for (x in 0 until w step stepSize) {
                    val a = sample(x, y)
                    val b = sample(x + stepSize, y)
                    val c = sample(x, y + stepSize)
                    val d = sample(x + stepSize, y + stepSize)
                    val scale = 1.0 / w

                    val e = (a + b + c + d) / 4.0 + (random.nextFloat() * 2 - 1) * stepSize * scale
                    setSample(x + halfStep, y + halfStep, e)
                }
            }
            for (y in 0 until w step stepSize) {
                for (x in 0 until w step stepSize) {
                    val a = sample(x, y)
                    val b = sample(x + stepSize, y)
                    val c = sample(x, y + stepSize)
                    val d = sample(x + halfStep, y + halfStep)
                    val e = sample(x + halfStep, y - halfStep)
                    val f = sample(x - halfStep, y + halfStep)
                    val scale = 1.0 / w

                    val H = (a + b + d + e) / 4.0 + (random.nextFloat() * 2 - 1) * stepSize * scale
                    val g = (a + c + d + f) / 4.0 + (random.nextFloat() * 2 - 1) * stepSize * scale
                    setSample(x + halfStep, y, H)
                    setSample(x, y + halfStep, g)
                }
            }
            stepSize /= 2
        } while (stepSize > 1)
    }

    private fun sample(x: Int, y: Int): Double {
        return values[(x and (w - 1)) + (y and (h - 1)) * w]
    }

    private fun setSample(x: Int, y: Int, value: Double) {
        values[(x and (w - 1)) + (y and (h - 1)) * w] = value
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Dibuja el mapa de ruido
        for (y in 0 until h) {
            for (x in 0 until w) {
                val value = sample(x, y)
                val colorValue = (value * 255).toInt().coerceIn(0, 255)
                paint.color = Color.rgb(colorValue, colorValue, colorValue)
                canvas.drawPoint(x.toFloat(), y.toFloat(), paint)
            }
        }
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        setMeasuredDimension(w, h)
    }
}