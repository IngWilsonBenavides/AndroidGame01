package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

class GrassTile(id: Int) : Tile(id) {
    override fun render(screen: Screen, level: Level, x: Int, y: Int) {
        screen.render(x * 16 + 0, y * 16 + 0, 0, Color.get(level.grassColor, level.grassColor, level.grassColor + 111, level.grassColor + 111), 0)
        screen.render(x * 16 + 8, y * 16 + 0, 0, Color.get(level.grassColor, level.grassColor, level.grassColor + 111, level.grassColor + 111), 0)
        screen.render(x * 16 + 0, y * 16 + 8, 0, Color.get(level.grassColor, level.grassColor, level.grassColor + 111, level.grassColor + 111), 0)
        screen.render(x * 16 + 8, y * 16 + 8, 0, Color.get(level.grassColor, level.grassColor, level.grassColor + 111, level.grassColor + 111), 0)
    }
}