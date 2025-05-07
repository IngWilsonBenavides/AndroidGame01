package com.w1ll1x.android_ld22.gfx

class Screen(private val w: Int, private val h: Int, private val sheet: SpriteSheet) {
    private val MAP_WIDTH = 64
    private val MAP_MASK = MAP_WIDTH - 1
    val colors = IntArray(MAP_WIDTH * MAP_WIDTH * 4)
    val databits = IntArray(MAP_WIDTH * MAP_WIDTH)

    init {
        for (i in databits.indices) {
            colors[i*4 + 0] = 0xFFFF00FF.toInt() // pink background fallback
            colors[i*4 + 1] = 0xFF00FFFF.toInt()
            colors[i*4 + 2] = 0xFFFFFF00.toInt()
            colors[i*4 + 3] = 0xFFFFFFFF.toInt()
            databits[i] = 1
        }
    }

    fun render(pixels: IntArray, offs: Int, row: Int) {
        for (yt in (0 until h step 8)) {
            for (xt in (0 until w step 8)) {
                val tileIndex = (xt/8 and MAP_MASK) + (yt/8 and MAP_MASK) * MAP_WIDTH
                val bits = databits[tileIndex] and 3
                val mirrorX = bits and BIT_MIRROR_X != 0
                for (y in 0 until 8) {
                    val sy = if (mirrorX) 7 - y else y
                    for (x in 0 until 8) {
                        val sx = if (mirrorX) 7 - x else x
                        val colIndex = tileIndex*4 + sheet.pixels[sx + sy*sheet.width]
                        pixels[(y+yt)*row + x + xt + offs] = colors[colIndex]
                    }
                }
            }
        }
    }

    companion object {
        const val BIT_MIRROR_X = 0x01
        const val BIT_MIRROR_Y = 0x02
    }
}