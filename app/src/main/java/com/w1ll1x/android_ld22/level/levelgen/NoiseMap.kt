package com.w1ll1x.android_ld22.level.levelgen

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import com.w1ll1x.android_ld22.level.tile.Tile
import java.util.Random

class NoiseMap @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : View(context, attrs, defStyle) {

    private val paint = Paint()
    private lateinit var bitmap: Bitmap
    //val w = 512
    //val h = 512

    init {
        val w = 128
        val h = 128

        val map: ByteArray = getMap(w, h)
        bitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888)

        for (y in 0 until h) {
            for (x in 0 until w) {
                val i = x + y * w
                val color = when (map[i].toInt()) {
                    Tile.water.id.toInt() -> 0xFF000080.toInt()    // opaque navy
                    Tile.grass.id.toInt() -> 0xFF208020.toInt()    // opaque dark green
                    Tile.rock.id.toInt() -> 0xFF404040.toInt()    // opaque dark gray
                    else -> 0xFF000000.toInt()    // fallback black
                }
                bitmap.setPixel(x, y, color)
            }
        }

    }


    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        // Forzamos el tamaño 512×512
        setMeasuredDimension(512, 512)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // Dibujamos el bitmap a toda la superficie de la vista
        canvas.drawBitmap(bitmap, 0f, 0f, paint)
    }

    companion object {
        private val random = Random()

        private fun generateNoise(w: Int, h: Int, featureSize: Int): DoubleArray {
            val values = DoubleArray(w * h) { 0.0 }

            // semilla inicial
            for (y in 0 until w step featureSize) {
                for (x in 0 until w step featureSize) {
                    setSample(values, x, y, w, h, (random.nextFloat() * 2f - 1f).toDouble())
                }
            }

            var stepSize = featureSize
            var scale = 1.0 / w
            var scaleMod = 1.0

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
                                (random.nextFloat() * 2f - 1f) * stepSize * scale * 0.5
                        val G = (a + b + c + f) / 4.0 +
                                (random.nextFloat() * 2f - 1f) * stepSize * scale * 0.5

                        setSample(values, x + halfStep, y, w, h, H)
                        setSample(values, x, y + halfStep, w, h, G)
                    }
                }
                stepSize /= 2
                scale *= (scaleMod + 1)
                scaleMod *= 0.3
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

        fun getMap(w: Int, h: Int): ByteArray {

            val noise1 = generateNoise(w, h, w / 4)
            val noise2 = generateNoise(w, h, w / 4)

            val map = ByteArray(w * h)

            for (y in 0 until h) {
                for (x in 0 until w) {
                    val i = x + y * w
                    // suma de ambos mapas
                    var v = kotlin.math.abs(noise1[i] + noise2[i]) * 3 - 2
                    // atenuación radial centrada en [-1..1]
                    var xd = x / (w - 1.0) * 2.0 - 1.0
                    var yd = y / (h - 1.0) * 2.0 - 1.0

                    if (xd < 0)
                        xd = -xd
                    if (yd < 0)
                        yd = -yd

                    var dist = if (xd >= yd) xd else yd
                    dist = dist * dist * dist * dist
                    dist = dist * dist * dist * dist
                    v = v + 1 - dist * 20.0

                    map[i] = when {
                        v < 0.0 -> Tile.water.id
                        v > 1.0 -> Tile.rock.id
                        else -> Tile.grass.id
                    }
                }
            }
            for (i in 0 until w * h / 1000) {
                val x = random.nextInt(w)
                val y = random.nextInt(h)
                repeat(60) {
                    val xx = x + random.nextInt(10) - random.nextInt(10)
                    val yy = y + random.nextInt(10) - random.nextInt(10)
                    if (xx in 0 until w && yy in 0 until h) {
                        val idx = xx + yy * w
                        if (map[idx] == Tile.grass.id) {
                            map[idx] = Tile.flower.id
                        }
                    }
                }
            }
            return map;
        }
    }
}
