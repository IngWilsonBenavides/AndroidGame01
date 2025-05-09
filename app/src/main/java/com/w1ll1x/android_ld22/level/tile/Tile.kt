package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.ld22.level.Level

abstract class Tile(id: Int) {
    val id: Byte = id.toByte()

    init {
        tiles[id] = this
    }

    abstract fun render(screen: Screen, level: Level, x: Int, y: Int)

    companion object {
        var tiles: Array<Tile?> = arrayOfNulls(256)
        var grass: Tile = GrassTile(0)
    }
}