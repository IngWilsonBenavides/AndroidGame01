package com.w1ll1x.android_ld22

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Bitmap.Config
import android.graphics.Canvas
import android.util.AttributeSet
import android.view.SurfaceHolder
import android.view.SurfaceView

class GameView(context: Context, attrs: AttributeSet? = null) :
    SurfaceView(context, attrs), SurfaceHolder.Callback, Runnable {

    private var thread: Thread? = null
    @Volatile
    var running = false

    companion object {
        // Lógica: 240×(16/9)
        const val HEIGHT = 240
        const val WIDTH = HEIGHT * 16 / 9
    }

    // Bitmap off‑screen donde pintas píxel a píxel
    private val bufferBitmap: Bitmap =
        Bitmap.createBitmap(WIDTH, HEIGHT, Config.RGB_565)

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

    override fun surfaceChanged(
        holder: SurfaceHolder, format: Int, w: Int, h: Int
    ) { /* no‑op */ }

    override fun run() {
        while (running) {
            tick()
            render()
        }
    }

    private fun tick() {
        // tu lógica de actualización
    }

    private fun render() {
        val canvas: Canvas? = holder.lockCanvas()
        canvas?.let {
            // dibuja el bitmap lógico estirado al tamaño de View (ya escalado en Activity)
            it.drawBitmap(bufferBitmap, null, it.clipBounds, null)
            holder.unlockCanvasAndPost(it)
        }
    }
}
