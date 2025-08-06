package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.entity.Mob
import com.w1ll1x.android_ld22.entity.particle.TextParticle
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level


class RockTile(id: Int) : Tile(id) {
    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        val col = Color.get(444, 444, 333, 333)
        val transitionColor = Color.get(111, 444, 555, level.grassColor)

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
                screen.render(x * 16 + 0, y * 16 + 0, 7 + 0 * 32, transitionColor, 3)
            }
        } else {
            screen.render(x * 16 + 0, y * 16 + 0, (if (l) 6 else 5) + (if (u) 2 else 1) * 32, transitionColor, 3)
        }
        if (!u && !r) {
            if (!ur) {
                screen.render(x * 16 + 8, y * 16 + 0, 1, col, 0)
            } else {
                screen.render(x * 16 + 8, y * 16 + 0, 8 + 0 * 32, transitionColor, 3)
            }
        } else {
            screen.render(x * 16 + 8, y * 16 + 0, (if (r) 4 else 5) + (if (u) 2 else 1) * 32, transitionColor, 3)
        }
        if (!d && !l) {
            if (!dl) {
                screen.render(x * 16 + 0, y * 16 + 8, 2, col, 0)
            } else {
                screen.render(x * 16 + 0, y * 16 + 8, 7 + 1 * 32, transitionColor, 3)
            }
        } else {
            screen.render(x * 16 + 0, y * 16 + 8, (if (l) 6 else 5) + (if (d) 0 else 1) * 32, transitionColor, 3)
        }
        if (!d && !r) {
            if (!dr) {
                screen.render(x * 16 + 8, y * 16 + 8, 3, col, 0)
            } else {
                screen.render(x * 16 + 8, y * 16 + 8, 8 + 1 * 32, transitionColor, 3)
            }
        } else {
            screen.render(x * 16 + 8, y * 16 + 8, (if (r) 4 else 5) + (if (d) 0 else 1) * 32, transitionColor, 3)
        }
    }

    override fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return false
    }

    override fun hurt(level: Level, x: Int, y: Int, source: Mob, dmg: Int, attackDir: Int) {
        val damage = level.getData(x, y) + dmg
        level.add(TextParticle("" + dmg, x * 16 + 8, y * 16 + 8, Color.get(-1, 500, 500, 500)))
        if (damage > 32) {
            level.setTile(x, y, grass, 0)
        } else {
            level.setData(x, y, damage)
        }
    }
}