package com.w1ll1x.android_ld22

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Bitmap.Config
import android.graphics.Canvas
import android.util.AttributeSet
import android.util.Log
import android.view.SurfaceHolder
import android.view.SurfaceView

class GameView(context: Context, attrs: AttributeSet? = null) :
    SurfaceView(context, attrs), SurfaceHolder.Callback, Runnable {

    private var thread: Thread? = null
    @Volatile
    var running = false

    companion object {
        const val HEIGHT = 240
        const val WIDTH = HEIGHT * 16 / 9
        private const val TICKS_PER_SECOND = 60.0
        private const val NS_PER_TICK = 1_000_000_000.0 / TICKS_PER_SECOND
    }

    // Bitmap off‑screen y array de píxeles
    private val bufferBitmap: Bitmap =
        Bitmap.createBitmap(WIDTH, HEIGHT, Config.RGB_565)
    private val pixels = IntArray(WIDTH * HEIGHT)
    private var tickCount = 0

    init {
        holder.addCallback(this)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        running = true
        thread = Thread(this).also { it.start() }
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        running = false
        thread?.join()
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, w: Int, h: Int) {}

    override fun run() {
        var lastTime = System.nanoTime()
        var unprocessed = 0.0
        var frames = 0
        var ticks = 0
        var timer = System.currentTimeMillis()

        while (running) {
            val now = System.nanoTime()
            unprocessed += (now - lastTime) / NS_PER_TICK
            lastTime = now
            var shouldRender = false

            // Procesar ticks fijos
            while (unprocessed >= 1) {
                ticks++
                tick()
                unprocessed -= 1
                shouldRender = true
            }

            // Pausa corta para evitar CPU al 100%
            try {
                Thread.sleep(2)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }

            // Renderizar solo si hubo tick
            if (shouldRender) {
                frames++
                render()
            }

            // Cada segundo, logear ticks y fps
            if (System.currentTimeMillis() - timer >= 1000) {
                Log.i("MiApp", "$ticks ticks, $frames fps")
                ticks = 0
                frames = 0
                timer += 1000
            }
        }
    }

    private fun tick() {
        tickCount++
        // lógica de actualización adicional aquí
    }

    private fun render() {
        // actualizar array de píxeles igual que en el Java original
        for (i in pixels.indices) {
            pixels[i] = i + tickCount
        }
        // volcar el array al Bitmap
        bufferBitmap.setPixels(pixels, 0, WIDTH, 0, 0, WIDTH, HEIGHT)

        // dibujar el Bitmap escalado en la pantalla
        val canvas: Canvas? = holder.lockCanvas()
        canvas?.let {
            it.drawBitmap(bufferBitmap, null, it.clipBounds, null)
            holder.unlockCanvasAndPost(it)
        }
    }
}