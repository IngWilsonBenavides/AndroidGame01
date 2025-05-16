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

        if (!u && !l) {
            screen.render(x * 16 + 0, y * 16 + 0, 0, col, 0)
        } else {
            // choose 4 if left side transition, else 5; row depends on u
            val sprite = (if (l) 4 else 5) + (1 - if (u) 0 else 1) * 32
            screen.render(x * 16 + 0, y * 16 + 0, sprite, transitionColor, 0)
        }

        if (!u && !r) {
            screen.render(x * 16 + 8, y * 16 + 0, 0, col, 0)
        } else {
            val sprite = (if (r) 6 else 5) + (1 - if (u) 0 else 1) * 32
            screen.render(x * 16 + 8, y * 16 + 0, sprite, transitionColor, 0)
        }

        if (!d && !l) {
            screen.render(x * 16 + 0, y * 16 + 8, 0, col, 0)
        }

        if (!d && !r) {
            screen.render(x * 16 + 8, y * 16 + 8, 0, col, 0)
        }
    }

    override fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return false
    }
}
