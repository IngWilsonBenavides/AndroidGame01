package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Mob
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

class FlowerTile(id: Int) : GrassTile(id) {
    init {
        tiles[id] = this
    }

    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        /*
        val flowerCol = Color.get(10, level.grassColor, 555, 550)
        val col = Color.get(level.grassColor, level.grassColor, level.grassColor + 111, level.grassColor + 111)
        screen.render(x * 16 + 0, y * 16 + 0, 1 + 1 * 32, flowerCol, 0)
        screen.render(x * 16 + 8, y * 16 + 0, 1, col, 0)
        screen.render(x * 16 + 0, y * 16 + 8, 2, col, 0)
        screen.render(x * 16 + 8, y * 16 + 8, 1 + 1 * 32, flowerCol, 0)
        */
        super.render(screen, level, x, y)
        val data = level.getData(x, y)
        val color = data % 16
        val shape = data / 16

        var flowerCol = 0
        if (color == 0)
            flowerCol = Color.get(10, level.grassColor, 555, 440)
        if (color == 1)
            flowerCol = Color.get(10, level.grassColor, 533, 400)
        if (color == 2)
            flowerCol = Color.get(10, level.grassColor, 115, 445)
        if (color == 3)
            flowerCol = Color.get(10, level.grassColor, 111, 0)

        if (shape == 0)
            screen.render(x * 16 + 0, y * 16 + 0, 1 + 1 * 32, flowerCol, 0)
        if (shape == 1)
            screen.render(x * 16 + 8, y * 16 + 0, 1 + 1 * 32, flowerCol, 0)
        if (shape == 2)
            screen.render(x * 16 + 0, y * 16 + 8, 1 + 1 * 32, flowerCol, 0)
        if (shape == 3)
            screen.render(x * 16 + 8, y * 16 + 8, 1 + 1 * 32, flowerCol, 0)
    }

    override fun hurt(level: Level, x: Int, y: Int, source: Mob, dmg: Int, attackDir: Int) {
        level.setTile(x, y, Tile.grass, 0)
    }
}
