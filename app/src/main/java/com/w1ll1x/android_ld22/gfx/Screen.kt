package com.w1ll1x.android_ld22.gfx

class Screen(private val w: Int, private val h: Int, private val sheet: SpriteSheet) {
    companion object {
        private const val MAP_WIDTH = 64
        private const val MAP_WIDTH_MASK = MAP_WIDTH - 1
        private const val SPRITE_SIZE = 8
    }

    private val colors = IntArray(MAP_WIDTH * MAP_WIDTH * 3).apply {
        // inicializar entrada 0..3 a magenta
        this[0] = 0xff00ff.toInt()
        this[1] = 0xff00ff.toInt()
        this[2] = 0xff00ff.toInt()
        this[3] = 0xff00ff.toInt()
    }
    private var xScroll = 0
    private var yScroll = 0

    fun render(pixels: IntArray, offs: Int, row: Int) {
        for (yt in (yScroll shr 3)..((yScroll + SPRITE_SIZE) shr 3)) {
            var y0 = yt + yScroll
            var y1 = y0 + SPRITE_SIZE
            if (y0 < 0) y0 = 0
            if (y1 > h) y1 = h
            for (xt in (xScroll shr 3)..((xScroll + SPRITE_SIZE) shr 3)) {
                var x0 = xt - xScroll
                var x1 = x0 + SPRITE_SIZE
                if (x0 < 0) x0 = 0
                if (x1 > w) x1 = w
                val tileIndex = (xt and MAP_WIDTH_MASK) + (yt and MAP_WIDTH_MASK) * MAP_WIDTH
                for (y in y0 until y1) {
                    var sp = ((y - yScroll) and 7) * sheet.width + ((x0 - xScroll) and 7)
                    var tp = offs + x0 + y * row
                    for (x in x0 until x1) {
                        // usar color magenta fijo
                        pixels[tp++] = 0xff00ff.toInt()
                        sp++
                    }
                }
            }
        }
    }
}