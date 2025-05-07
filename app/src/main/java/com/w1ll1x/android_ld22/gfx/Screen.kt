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

            if (i % 2 == 0)
                databits[i] += 1
            if (i / MAP_WIDTH % 2 == 0)
                databits[i] += 2
        }
    }

    fun render(pixels: IntArray, offs: Int, row: Int) {
        for (yt in yScroll shr 3 until ((yScroll + h) shr 3) + 1) {
            var yp: Int = yt * 8 - yScroll

            for (xt in xScroll shr 3 until ((xScroll + w) shr 3) + 1) {
                var xp: Int = xt * 8 - xScroll

                val tileIndex = (xt and MAP_WIDTH_MASK) + (yt and MAP_WIDTH_MASK) * MAP_WIDTH
                val bits = databits[tileIndex] and 3

                var mirrorX: Boolean = (bits and BIT_MIRROR_X) > 0
                val mirrorY = (bits and BIT_MIRROR_Y) > 0

                for (y in 0..7) {
                    var ys = y
                    if (mirrorY) ys = 7 - y
                    if (y + yp < 0) continue
                    if (y + yp >= h) continue

                    for (x in 0..7) {
                        if (x + xp < 0) continue
                        if (x + xp >= w) continue
                        var xs = x
                        if (mirrorX) xs = 7 - x
                        val col = tileIndex * 4 + sheet.pixels[xs + ys * sheet.width]
                        pixels[x + xp + (y + yp) * row + offs] = colors[col]
                    }
                }
            }
        }
    }
}