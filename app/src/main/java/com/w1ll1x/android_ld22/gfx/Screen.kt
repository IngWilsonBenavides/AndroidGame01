package com.w1ll1x.android_ld22.gfx


class Screen(val w: Int, val h: Int, private val sheet: SpriteSheet) {
    private val sprites = ArrayList<Sprite>()

    companion object {
        private const val MAP_WIDTH = 64
        private const val MAP_WIDTH_MASK = MAP_WIDTH - 1

        const val BIT_MIRROR_X = 0x01
        const val BIT_MIRROR_Y = 0x02
    }

    val tiles = IntArray(MAP_WIDTH * MAP_WIDTH * 2)
    val colors = IntArray(MAP_WIDTH * MAP_WIDTH * 4)
    val databits = IntArray(MAP_WIDTH * MAP_WIDTH)
    var xScroll = 0
    var yScroll = 0

    init {
        for (i in 0 until MAP_WIDTH * MAP_WIDTH) {
            colors[i * 4 + 0] = 0xff00ff
            colors[i * 4 + 1] = 0x00ffff
            colors[i * 4 + 2] = 0xffff00
            colors[i * 4 + 3] = 0xffffff

            //databits[i] = 1  // Bit de espejo X activado por defecto
            if (i % 2 == 0)
                databits[i] += 1
            if (i / MAP_WIDTH % 2 == 0)
                databits[i] += 2
        }
    }

    fun render(pixels: IntArray, offs: Int, row: Int) {
        for (yt in yScroll shr 3 until ((yScroll + h) shr 3) + 1) {
            var y0 = yt * 8 - yScroll
            var y1 = y0 + 8
            if (y0 < 0) y0 = 0
            if (y1 > h) y1 = h

            for (xt in xScroll shr 3 until ((xScroll + w) shr 3) + 1) {
                var x0 = xt * 8 - xScroll
                var x1 = x0 + 8
                if (x0 < 0) x0 = 0
                if (x1 > w) x1 = w

                val tileIndex = (xt and MAP_WIDTH_MASK) + (yt and MAP_WIDTH_MASK) * MAP_WIDTH
                val bits = databits[tileIndex] and 3

                var spa = 1
                if ((bits and BIT_MIRROR_X) > 0) spa = -1

                for (y in y0 until y1) {
                    var sp = ((y + yScroll) and 7) * sheet.width + ((x0 + xScroll) and 7)
                    if ((bits and BIT_MIRROR_Y) > 0) {
                        sp = ((yScroll - y) and 7) * sheet.width + ((x0 + xScroll) and 7)
                    }
                    var tp = offs + x0 + y * row

                    sp += (bits and BIT_MIRROR_X) * 9 - 1

                    for (x in x0 until x1) {
                        sp += spa
                        val col = tileIndex * 4 + sheet.pixels[sp]
                        pixels[tp++] = colors[col]
                    }
                }
            }
        }
    }
}