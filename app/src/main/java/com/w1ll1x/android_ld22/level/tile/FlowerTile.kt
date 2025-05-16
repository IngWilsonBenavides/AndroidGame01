package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

class FlowerTile(id: Int) : GrassTile(id) {
    init {
        tiles[id] = this
    }

    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        val flowerCol = Color.get(10, level.grassColor, 555, 550)
        val col = Color.get(level.grassColor, level.grassColor, level.grassColor + 111, level.grassColor + 111)
        screen.render(x * 16 + 0, y * 16 + 0, 1 + 1 * 32, flowerCol, 0)
        screen.render(x * 16 + 8, y * 16 + 0, 1, col, 0)
        screen.render(x * 16 + 0, y * 16 + 8, 2, col, 0)
        screen.render(x * 16 + 8, y * 16 + 8, 1 + 1 * 32, flowerCol, 0)
    }
}
