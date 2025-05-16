package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

class WaterTile(id: Int) : Tile(id) {

    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        val col = Color.get(4, 4, 335, 335)
        val transitionColor = Color.get(100, 4, 211, level.grassColor)

        val u = level.getTile(x, y - 1) != this
        val d = level.getTile(x, y + 1) != this
        val l = level.getTile(x - 1, y) != this
        val r = level.getTile(x + 1, y) != this

        // Top‐left corner
        if (!u && !l) {
            screen.render(x * 16, y * 16, 0, col, 0)
        } else {
            val sprite = (if (l) 4 else 5) + (if (u) 0 else 1) * 32
            screen.render(x * 16, y * 16, sprite, transitionColor, 0)
        }

        // Top‐right corner
        if (!u && !r) {
            screen.render(x * 16 + 8, y * 16, 0, col, 0)
        } else {
            val sprite = (if (r) 6 else 5) + (if (u) 0 else 1) * 32
            screen.render(x * 16 + 8, y * 16, sprite, transitionColor, 0)
        }

        // Bottom‐left corner
        if (!d && !l) {
            screen.render(x * 16, y * 16 + 8, 0, col, 0)
        } else {
            val sprite = (if (l) 4 else 5) + (if (d) 2 else 1) * 32
            screen.render(x * 16, y * 16 + 8, sprite, transitionColor, 0)
        }

        // Bottom‐right corner
        if (!d && !r) {
            screen.render(x * 16 + 8, y * 16 + 8, 0, col, 0)
        } else {
            val sprite = (if (r) 6 else 5) + (if (d) 2 else 1) * 32
            screen.render(x * 16 + 8, y * 16 + 8, sprite, transitionColor, 0)
        }
    }

    override fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return false
    }
}
