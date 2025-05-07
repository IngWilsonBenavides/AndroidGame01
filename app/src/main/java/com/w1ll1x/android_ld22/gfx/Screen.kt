package com.w1ll1x.android_ld22.gfx

class Screen(val w: Int, val h: Int, val sheet: SpriteSheet) {
    companion object {
        private const val MAP_WIDTH = 64
        private const val MAP_WIDTH_MASK = MAP_WIDTH - 1
        private const val TILE_SIZE = 8
    }

    var xScroll = 0
    var yScroll = 0
    val tiles = IntArray(MAP_WIDTH * MAP_WIDTH * 2)
    val colors = IntArray(MAP_WIDTH * MAP_WIDTH * 4)
    val databits = IntArray(MAP_WIDTH * MAP_WIDTH)

    init {
        // inicializar paleta
        colors[0] = 0xff00ff.toInt()
        colors[1] = 0x00ffff.toInt()
        colors[2] = 0xffff00.toInt()
        colors[3] = 0xffffff.toInt()
    }

    fun render(pixels: IntArray, offs: Int, row: Int) {
        for (yt in (yScroll shr 3)..((yScroll + h) shr 3)) {
            val y0 = yt * TILE_SIZE - yScroll
            val y1 = y0 + TILE_SIZE
            for (xt in (xScroll shr 3)..((xScroll + w) shr 3)) {
                val x0 = xt * TILE_SIZE - xScroll
                val x1 = x0 + TILE_SIZE
                val tileIndex = (xt and MAP_WIDTH_MASK) + (yt and MAP_WIDTH_MASK) * MAP_WIDTH

                for (y in maxOf(0, y0) until minOf(h, y1)) {
                    var sp = ((y + yScroll) and 7) * sheet.width + ((x0 + xScroll) and 7)
                    var tp = offs + maxOf(0, x0) + y * row
                    for (x in maxOf(0, x0) until minOf(w, x1)) {
                        val col = tileIndex * 4 + sheet.pixels[sp++] // índice en palette
                        pixels[tp++] = colors[col]
                    }
                }
            }
        }
    }
}