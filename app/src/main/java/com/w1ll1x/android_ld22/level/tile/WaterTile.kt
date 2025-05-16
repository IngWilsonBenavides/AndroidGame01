package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

class WaterTile(id: Int) : Tile(id) {

    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        val col = Color.get(4, 4, 335, 335)

        screen.render(x * 16 + 0, y * 16 + 0, 0, col, 0)
        screen.render(x * 16 + 8, y * 16 + 0, 0, col, 0)
        screen.render(x * 16 + 0, y * 16 + 8, 0, col, 0)
        screen.render(x * 16 + 8, y * 16 + 8, 0, col, 0)
    }

    override fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return false
    }
}
