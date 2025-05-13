package com.w1ll1x.android_ld22.level.levelgen

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import java.util.Random
import kotlin.math.max
import kotlin.math.min

class NoiseMap @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : View(context, attrs, defStyle) {

    // **PARÁMETROS FIJOS** según tu main Java original
    private val w = 512
    private val h = 512

    private val paint = Paint()
    private val bitmap: Bitmap

    init {
        // 1) Generamos los dos mapas de ruido
        val noise1 = generateNoise(w, h, 32)
        val noise2 = generateNoise(w, h, 64)

        // 2) Combinamos ambos mapas y atenuamos radialmente
        bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)
        for (y in 0 until h) {
            for (x in 0 until w) {
                val i = x + y * w
                // suma de ambos mapas
                var v = noise1[i] + noise2[i]
                // atenuación radial centrada en [-1..1]
                val xd = x / (w - 1.0) * 2.0 - 1.0
                val yd = y / (h - 1.0) * 2.0 - 1.0
                v += 1.0 - (xd * xd + yd * yd) * 4.0
                // mapeo a 0..255

                val br = if (v < 0) 0 else 255
                val col = (0xFF shl 24) or (br shl 16) or (br shl 8) or br
                bitmap.setPixel(x, y, col)
            }
        }
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        // Forzamos el tamaño 512×512
        setMeasuredDimension(w, h)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // Dibujamos el bitmap a toda la superficie de la vista
        canvas.drawBitmap(bitmap, 0f, 0f, paint)
    }

    companion object {
        private val random = Random()

        // Traducción directa de tu constructor Java (diamond–square)
        private fun generateNoise(w: Int, h: Int, featureSize: Int): DoubleArray {
            val values = DoubleArray(w * h) { 0.0 }

            // semilla inicial
            for (y in 0 until w step featureSize) {
                for (x in 0 until w step featureSize) {
                    values[(x and (w - 1)) + (y and (h - 1)) * w] =
                        (random.nextFloat() * 2f - 1f).toDouble()
                }
            }

            var stepSize = featureSize
            var scale = 1.0 / w

            do {
                val halfStep = stepSize / 2

                // diamond
                for (y in 0 until w step stepSize) {
                    for (x in 0 until w step stepSize) {
                        val a = sample(values, x, y, w, h)
                        val b = sample(values, x + stepSize, y, w, h)
                        val c = sample(values, x, y + stepSize, w, h)
                        val d = sample(values, x + stepSize, y + stepSize, w, h)
                        val e = (a + b + c + d) / 4.0 +
                                (random.nextFloat() * 2f - 1f) * stepSize * scale
                        setSample(values, x + halfStep, y + halfStep, w, h, e)
                    }
                }

                // square
                for (y in 0 until w step stepSize) {
                    for (x in 0 until w step stepSize) {
                        val a = sample(values, x, y, w, h)
                        val b = sample(values, x + stepSize, y, w, h)
                        val c = sample(values, x, y + stepSize, w, h)
                        val d = sample(values, x + halfStep, y + halfStep, w, h)
                        val e = sample(values, x + halfStep, y - halfStep, w, h)
                        val f = sample(values, x - halfStep, y + halfStep, w, h)

                        val H = (a + b + d + e) / 4.0 +
                                (random.nextFloat() * 2f - 1f) * stepSize * scale
                        val G = (a + b + c + f) / 4.0 +
                                (random.nextFloat() * 2f - 1f) * stepSize * scale

                        setSample(values, x + halfStep, y, w, h, H)
                        setSample(values, x, y + halfStep, w, h, G)
                    }
                }

                stepSize /= 2
                scale *= 1.4
            } while (stepSize > 1)

            return values
        }

        private fun sample(
            values: DoubleArray,
            x: Int, y: Int,
            w: Int, h: Int
        ): Double {
            val xi = x and (w - 1)
            val yi = y and (h - 1)
            return values[xi + yi * w]
        }

        private fun setSample(
            values: DoubleArray,
            x: Int, y: Int,
            w: Int, h: Int,
            v: Double
        ) {
            val xi = x and (w - 1)
            val yi = y and (h - 1)
            values[xi + yi * w] = v
        }
    }
}
