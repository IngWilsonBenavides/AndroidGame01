package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

class StoneTile(id: Int) : Tile(id) {

    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        val col = Color.get(4, 4, 5, 5)
        val transitionColor = Color.get(100, 4, 211, level.grassColor)

        val u = level.getTile(x, y - 1) != this
        val d = level.getTile(x, y + 1) != this
        val l = level.getTile(x - 1, y) != this
        val r = level.getTile(x + 1, y) != this

        val ul = level.getTile(x - 1, y - 1) != this
        val dl = level.getTile(x - 1, y + 1) != this
        val ur = level.getTile(x + 1, y - 1) != this
        val dr = level.getTile(x + 1, y + 1) != this

        if (!u && !l) {
            if (!ul) {
                screen.render(x * 16 + 0, y * 16 + 0, 0, col, 0)
            } else {
                screen.render(x * 16 + 0, y * 16 + 0, 8 + 1 * 32, transitionColor, 0)
            }
        } else {
            screen.render(x * 16 + 0, y * 16 + 0, (if (l) 4 else 5) + (if (u) 0 else 1) * 32, transitionColor, 0)
        }
        if (!u && !r) {
            if (!ur) {
                screen.render(x * 16 + 8, y * 16 + 0, 1, col, 0)
            } else {
                screen.render(x * 16 + 8, y * 16 + 0, 7 + 1 * 32, transitionColor, 0)
            }
        } else {
            screen.render(x * 16 + 8, y * 16 + 0, (if (r) 6 else 5) + (if (u) 0 else 1) * 32, transitionColor, 0)
        }
        if (!d && !l) {
            if (!dl) {
                screen.render(x * 16 + 0, y * 16 + 8, 2, col, 0)
            } else {
                screen.render(x * 16 + 0, y * 16 + 8, 8 + 0 * 32, transitionColor, 0)
            }
        } else {
            screen.render(x * 16 + 0, y * 16 + 8, (if (l) 4 else 5) + (if (d) 2 else 1) * 32, transitionColor, 0)
        }
        if (!d && !r) {
            if (!dr) {
                screen.render(x * 16 + 8, y * 16 + 8, 3, col, 0)
            } else {
                screen.render(x * 16 + 8, y * 16 + 8, 7 + 0 * 32, transitionColor, 0)
            }
        } else {
            screen.render(x * 16 + 8, y * 16 + 8, (if (r) 6 else 5) + (if (d) 2 else 1) * 32, transitionColor, 0)
        }
    }

    override fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return false
    }
}
