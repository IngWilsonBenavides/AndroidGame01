package com.w1ll1x.android_ld22

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Rect
import android.util.AttributeSet
import android.util.Log
import android.view.SurfaceHolder
import android.view.SurfaceView
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.gfx.SpriteSheet

class GameView(context: Context, attrs: AttributeSet? = null) :
    SurfaceView(context, attrs), SurfaceHolder.Callback, Runnable {

    private var thread: Thread? = null

    @Volatile
    var running = false

    companion object {
        const val HEIGHT = 120
        const val WIDTH = HEIGHT + HEIGHT
        const val SCALE = 5
        private const val TICKS_PER_SECOND = 60.0
        private const val NS_PER_TICK = 1_000_000_000.0 / TICKS_PER_SECOND
    }

    private val bufferBitmap: Bitmap =
        Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.RGB_565)
    private val pixels = IntArray(WIDTH * HEIGHT)
    private var tickCount = 0
    private lateinit var screen: Screen

    private val colors = IntArray(256)

    init {
        holder.addCallback(this)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        init()
        val icons = BitmapFactory.decodeResource(resources, R.drawable.icons2)
        screen = Screen(WIDTH, HEIGHT, SpriteSheet(icons))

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
        var shouldRender: Boolean

        while (running) {
            val now = System.nanoTime()
            unprocessed += (now - lastTime) / NS_PER_TICK
            lastTime = now
            shouldRender = false

            while (unprocessed >= 1) {
                ticks++
                tick()
                unprocessed -= 1
                shouldRender = true
            }
            Thread.sleep(2)

            if (shouldRender) {
                frames++
                render()
            }
            if (System.currentTimeMillis() - timer >= 1000) {
                Log.i("GameView", "${ticks} ticks, ${frames} fps")
                ticks = 0; frames = 0; timer += 1000
            }
        }
    }

    private fun tick() {
        tickCount++
        if (InputState.up) screen.yScroll--
        if (InputState.down) screen.yScroll++
        if (InputState.left) screen.xScroll--
        if (InputState.right) screen.xScroll++
    }

    private fun init() {
        var pp = 0
        for (r in 0..5) {
            for (g in 0..5) {
                for (b in 0..5) {
                    colors[pp++] = (r * 255 / 5) shl 16 or ((g * 255 / 5) shl 8) or (b * 255 / 5)
                }
            }
        }
    }

    private fun render() {
        // renderizado de tiles sobre pixels
        screen.render()
        screen.render(0, 0, 0 + 14 * 32, Color.get(-1, 555, 555, 555), 0)
        screen.render(8, 0, 1 + 14 * 32, Color.get(-1, 555, 555, 555), 0)
        screen.render(0, 8, 0 + 15 * 32, Color.get(-1, 555, 555, 555), 0)
        screen.render(8, 8, 1 + 15 * 32, Color.get(-1, 555, 555, 555), 0)
        for (y in 0 until screen.h) {
            for (x in 0 until screen.w) {
                pixels[x + y * WIDTH] = colors[screen.pixels.get(x + y * screen.w)]
            }
        }
        bufferBitmap.setPixels(pixels, 0, WIDTH, 0, 0, WIDTH, HEIGHT)

        val canvas: Canvas? = holder.lockCanvas()
        canvas?.let {
            it.drawColor(android.graphics.Color.BLACK)
            val ww = WIDTH * SCALE
            val hh = HEIGHT * SCALE
            val xo = (width - ww) / 2
            val yo = (height - hh) / 2
            it.drawBitmap(bufferBitmap, null, Rect(xo, yo, xo + ww, yo + hh), null)
            holder.unlockCanvasAndPost(it)
        }
    }
}