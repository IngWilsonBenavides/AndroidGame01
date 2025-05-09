package com.w1ll1x.ld22.level

import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.tile.Tile

class Level(var w: Int, var h: Int) {
    var tiles: ByteArray = ByteArray(w * h)
    var data: ByteArray = ByteArray(w * h)

    var grassColor: Int = 141

    init {
        for (i in 0 until w * h) {
            tiles[i] = Tile.grass.id
        }
    }

    fun render(screen: Screen, xScroll: Int, yScroll: Int) {
        val xo = xScroll shr 4
        val yo = yScroll shr 4
        val w = (screen.w + 15) shr 4
        val h = (screen.h + 15) shr 4
        screen.setOffset(xScroll, yScroll)
        var y = yo
        while (y + yo < h) {
            var x = xo
            while (x + xo < w) {
                getTile(x, y)?.render(screen, this, x, y)
                x++
            }
            y++
        }
        screen.setOffset(0, 0)
    }

    private fun getTile(x: Int, y: Int): Tile? {
        if (x < 0 || y < 0 || x >= w || y >= h) return Tile.grass
        return Tile.tiles[tiles[x + y * w].toInt()]
    }
}