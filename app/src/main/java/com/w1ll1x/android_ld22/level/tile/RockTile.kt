package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level


class RockTile(id: Int) : Tile(id) {
    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        val rc1 = 111
        val rc2 = 333
        val rc3 = 555
        screen.render(x * 16 + 0, y * 16 + 0, 32, Color.get(rc1, level.grassColor, rc2, rc3), 0)
        screen.render(x * 16 + 8, y * 16 + 0, 32, Color.get(rc1, level.grassColor, rc2, rc3), 0)
        screen.render(x * 16 + 0, y * 16 + 8, 32, Color.get(rc1, level.grassColor, rc2, rc3), 0)
        screen.render(x * 16 + 8, y * 16 + 8, 32, Color.get(rc1, level.grassColor, rc2, rc3), 0)
    }

    override fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return false
    }
}