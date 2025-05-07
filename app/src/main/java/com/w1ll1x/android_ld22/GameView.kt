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

    // Tamaño lógico
    companion object {
        const val HEIGHT = 240
        const val WIDTH = HEIGHT * 16 / 9
    }

    // Imagen donde pintamos píxel a píxel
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
    ) { /* no‑op */
    }

    override fun run() {
        while (running) {
            tick()
            render()
        }
    }

    private fun tick() {
        // lógica de actualización aquí
    }

    private fun render() {
        val canvas: Canvas? = holder.lockCanvas()
        canvas?.let {
            // estira el bitmap lógico al tamaño real de la vista
            it.drawBitmap(bufferBitmap, null, it.clipBounds, null)
            holder.unlockCanvasAndPost(it)
        }
    }
}
