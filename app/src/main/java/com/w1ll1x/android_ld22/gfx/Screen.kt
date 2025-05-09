package com.w1ll1x.android_ld22.gfx


class Screen(val w: Int, val h: Int, private val sheet: SpriteSheet) {
    private val sprites = mutableListOf<Sprite>()
    /**
    private var tiles: IntArray = IntArray(MAP_WIDTH * MAP_WIDTH)
    private var colors: IntArray = IntArray(MAP_WIDTH * MAP_WIDTH)
    private var databits: IntArray = IntArray(MAP_WIDTH * MAP_WIDTH)
    */
    var xOffset: Int = 0
    var yOffset: Int = 0

    var xScroll: Int = 0
    var yScroll: Int = 0

    var pixels: IntArray = IntArray(w * h)

    init {
        /**
        val random = Random()
        for (i in 0 until MAP_WIDTH * MAP_WIDTH) {
            colors[i] = Color.get(0, 40, 50, 40)
            tiles[i] = 0
            if (random.nextInt(40) == 0) {
                tiles[i] = 32
                colors[i] = Color.get(111, 40, 222, 333)
                databits[i] = random.nextInt(2)
            } else if (random.nextInt(40) == 0) {
                tiles[i] = 33
                colors[i] = Color.get(20, 40, 30, 550)
            } else {
                tiles[i] = random.nextInt(4)
                databits[i] = random.nextInt(4)
            }
        }
        Font.setMap("Prueba de texto en pantalla", this, 0, 0, Color.get(0, 555, 555, 555))
        */
    }


    fun clear() {
        for (i in pixels.indices) {
            pixels[i] = 255
        }
    }

    /**
    fun renderBackground() {
        for (yt in (yScroll shr 3)..((yScroll + h) shr 3)) {
            val yp = yt * 8 - yScroll

            for (xt in (xScroll shr 3)..((xScroll + w) shr 3)) {
                val xp = xt * 8 - xScroll
                val ti = (xt and (MAP_WIDTH_MASK)) + (yt and (MAP_WIDTH_MASK)) * MAP_WIDTH
                render(xp, yp, tiles[ti], colors[ti], databits[ti])
            }
        }
        for (i in sprites.indices) {
            val s = sprites[i]
            render(s.x, s.y, s.img, s.col, s.bits)
        }
        sprites.clear()
    }
    */

    fun render(xp: Int, yp: Int, tile: Int, colors: Int, bits: Int) {
        val xpp = xp - xOffset
        val ypp = yp - yOffset
        val mirrorX = (bits and BIT_MIRROR_X) > 0
        val mirrorY = (bits and BIT_MIRROR_Y) > 0

        val xTile = tile % 32
        val yTile = tile / 32
        val toffs = xTile * 8 + yTile * 8 * sheet.width

        for (y in 0..7) {
            var ys = y
            if (mirrorY) ys = 7 - y
            if (y + ypp < 0 || y + ypp >= h) continue

            for (x in 0..7) {
                if (x + xpp < 0 || x + xpp >= w) continue

                var xs = x
                if (mirrorX) xs = 7 - x
                val col = (colors shr (sheet.pixels[xs + ys * sheet.width + toffs] * 8)) and 255
                if (col < 255) pixels[x + xpp + (y + ypp) * w] = col
            }
        }
    }

    fun setOffset(xOffset: Int, yOffset: Int) {
        this.xOffset = xOffset
        this.yOffset = yOffset
    }

    /**
    fun setTile(x: Int, y: Int, tile: Int, color: Int, bits: Int) {
        val tp = (x and MAP_WIDTH_MASK) + (y and MAP_WIDTH_MASK) * MAP_WIDTH
        tiles[tp] = tile
        colors[tp] = color
        databits[tp] = bits
    }
    */

    companion object {
        /**
        private const val MAP_WIDTH = 64
        private const val MAP_WIDTH_MASK = MAP_WIDTH - 1
        */

        const val BIT_MIRROR_X: Int = 0x01
        const val BIT_MIRROR_Y: Int = 0x02
    }
}