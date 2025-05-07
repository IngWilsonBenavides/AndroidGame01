package com.w1ll1x.android_ld22.gfx

class Screen(private val w: Int, private val h: Int, private val sheet: SpriteSheet) {
    private val sprites = mutableListOf<Sprite>()

    companion object {
        private const val MAP_WIDTH = 64
        private const val MAP_WIDTH_MASK = MAP_WIDTH - 1
        private const val SPRITE_SHEET_SIZE = 8 // asume 8×8 sprites
    }

    private val tiles = IntArray(MAP_WIDTH * MAP_WIDTH * 2)
    private val colors = IntArray(MAP_WIDTH * MAP_WIDTH * 3)
    private val databits = IntArray(MAP_WIDTH * MAP_WIDTH)
    private var xScroll = 0
    private var yScroll = 0

    fun render(pixels: IntArray, offs: Int, row: Int) {
        for (yt in (yScroll shr 3)..((yScroll + 8) shr 3)) {
            var y0 = yt + yScroll
            var y1 = y0 + 8
            if (y0 < 0) y0 = 0
            if (y1 > h) y1 = h
            for (xt in (xScroll shr 3)..((xScroll + 8) shr 3)) {
                var x0 = xt - xScroll
                var x1 = x0 + 8
                if (x0 < 0) x0 = 0
                if (x1 > w) x1 = w
                val tileIndex = (xt and MAP_WIDTH_MASK) + (yt and MAP_WIDTH_MASK) * MAP_WIDTH

                for (y in y0 until y1) {
                    val spStart = ((y - yScroll) and 7) * SPRITE_SHEET_SIZE + ((x0 - xScroll) and 7)
                    var sp = spStart
                    var tp = offs + x0 + y * row
                    for (x in x0 until x1) {
                        pixels[tp++] = colors[tileIndex * 4 + sheet.pixels[sp++]]
                    }
                }
            }
        }
    }
}