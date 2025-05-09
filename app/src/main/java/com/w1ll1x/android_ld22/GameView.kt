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
import com.w1ll1x.android_ld22.entity.Player
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Font
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.gfx.SpriteSheet
import com.w1ll1x.android_ld22.level.Level


class GameView(context: Context, attrs: AttributeSet? = null) : SurfaceView(context, attrs), SurfaceHolder.Callback, Runnable {

    private var thread: Thread? = null
    private var hasFocus = true

    @Volatile
    var running = false

    companion object {
        const val HEIGHT = 120
        const val WIDTH = HEIGHT + HEIGHT
        const val SCALE = 5
        private const val TICKS_PER_SECOND = 60
        private const val NS_PER_TICK = 1_000_000_000.0 / TICKS_PER_SECOND
    }

    private val bufferBitmap: Bitmap = Bitmap.createBitmap(WIDTH, HEIGHT, Bitmap.Config.RGB_565)
    private val pixels = IntArray(WIDTH * HEIGHT)
    private lateinit var screen: Screen
    private var walkDist = 0
    private var dir = 0

    private val colors1 = IntArray(256)
    private val colors2 = IntArray(256)
    private var tickCount = 0
    private var level: Level
    private var player: Player

    init {
        holder.addCallback(this)
        isFocusable = true
        isFocusableInTouchMode = true

        level = Level(8, 8)
        player = Player()

        level.add(player);

        var pp = 0
        for (r in 0..5) {
            for (g in 0..5) {
                for (b in 0..5) {
                    val rr = (r * 255 / 5)
                    val gg = (g * 255 / 5)
                    val bb = (b * 255 / 5)
                    val mid = (rr * 30 + gg * 59 + bb * 11) / 100
                    val r1 = ((rr + mid) / 2) * 200 / 255 + 10
                    val g1 = ((gg + mid) / 2) * 200 / 255 + 10
                    val b1 = ((bb + mid) / 2) * 200 / 255 + 15
                    colors1[pp] = r1 shl 16 or (g1 shl 8) or b1

                    val r2 = ((rr + mid) / 2) * 200 / 255 + 45
                    val g2 = ((gg + mid) / 2) * 200 / 255 + 45
                    val b2 = ((bb + mid) / 2) * 200 / 255 + 55
                    colors2[pp++] = r2 shl 16 or (g2 shl 8) or b2
                }
            }
        }
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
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
                Log.i("GameView", "$ticks ticks, $frames fps")
                ticks = 0; frames = 0; timer += 1000
            }
        }
    }

    private fun tick() {
        tickCount++
        var xa = 0
        var ya = 0
        if (InputState.up) {
            ya--
        }
        if (InputState.down) {
            ya++
        }
        if (InputState.left) {
            xa--
        }
        if (InputState.right) {
            xa++
        }
        if (xa != 0 || ya != 0) {
            if (xa < 0) dir = 2
            if (xa > 0) dir = 3
            if (ya < 0) dir = 1
            if (ya > 0) dir = 0
            player.move(xa, ya)
            walkDist++
        }
    }


    private fun render() {
        val xScroll = player.x - screen.w / 2
        val yScroll = player.y - screen.h / 2
        level.render(screen, xScroll, yScroll)
        for (y in 0 until screen.h) {
            for (x in 0 until screen.w) {
                pixels[x + y * WIDTH] = colors1[screen.pixels[x + y * screen.w]]
            }
        }
        screen.clear()

        run {
            val xo = WIDTH / 2 - 8
            val yo = HEIGHT / 2 - 8

            var xt = 0
            val yt = 14

            var flip1 = (walkDist shr 3) and 1
            var flip2 = (walkDist shr 3) and 1

            if (dir == 1) {
                xt += 2
            }
            if (dir > 1) {
                flip1 = 0
                flip2 = (walkDist shr 5) and 1
                if (dir == 2) {
                    flip1 = 1
                }
                xt = 4 + ((walkDist shr 3) and 1) * 2
            }

            screen.render(xo + 8 * flip1, yo + 0, xt + yt * 32, Color.get(-1, 100, 220, 532), flip1)
            screen.render(xo + 8 - 8 * flip1, yo + 0, xt + 1 + yt * 32, Color.get(-1, 100, 220, 532), flip1)
            screen.render(xo + 8 * flip2, yo + 8, xt + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2)
            screen.render(xo + 8 - 8 * flip2, yo + 8, xt + 1 + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2)
        }
        Font.draw("Testing the 0341879123", screen, 0, 0, Color.get(-1, 555, 555, 555))
        if (!this.hasFocus) {
            val msg = "Click to Focus!"
            val xx = (WIDTH - msg.length * 8) / 2
            val yy = (HEIGHT - 8) / 2
            val w = msg.length
            val h = 1

            screen.render(xx - 8, yy - 8, 0 + 13 * 32, Color.get(-1, 1, 5, 445), 0)
            screen.render(xx + w * 8, yy - 8, 0 + 13 * 32, Color.get(-1, 1, 5, 445), 1)
            screen.render(xx - 8, yy + 8, 0 + 13 * 32, Color.get(-1, 1, 5, 445), 2)
            screen.render(xx + w * 8, yy + 8, 0 + 13 * 32, Color.get(-1, 1, 5, 445), 3)

            for (x in 0 until w) {
                screen.render(xx + x * 8, yy - 8, 1 + 13 * 32, Color.get(-1, 1, 5, 445), 0)
                screen.render(xx + x * 8, yy + 8, 1 + 13 * 32, Color.get(-1, 1, 5, 445), 2)
            }
            for (y in 0 until h) {
                screen.render(xx - 8, yy + y * 8, 2 + 13 * 32, Color.get(-1, 1, 5, 445), 0)
                screen.render(xx + w * 8, yy + y * 8, 2 + 13 * 32, Color.get(-1, 1, 5, 445), 1)
            }

            if ((tickCount / 20) % 2 == 0) {
                Font.draw(msg, screen, xx, yy, Color.get(5, 333, 333, 333))
            } else {
                Font.draw(msg, screen, xx, yy, Color.get(5, 555, 555, 555))
            }
        }
        for (y in 0 until screen.h) {
            for (x in 0 until screen.w) {
                val cc = screen.pixels[x + y * screen.w]
                if (cc < 255) pixels[x + y * WIDTH] = colors2[cc]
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

    fun onFocusChange(hasFocus: Boolean) {
        this.hasFocus = hasFocus
        Log.i("GameView", "Focus change in GameView: $hasFocus")
    }
}