package com.w1ll1x.android_ld22.level.tile

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.entity.Mob
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

abstract class Tile(id: Int) {
    val id: Byte = id.toByte()

    init {
        tiles[id] = this
    }

    abstract fun render(screen: Screen, level: Level, x: Int, y: Int)

    open fun mayPass(level: Level, x: Int, y: Int, e: Entity): Boolean {
        return true
    }

    open fun hurt(level: Level, x: Int, y: Int, source: Mob, dmg: Int, attackDir: Int) {

    }

    companion object {
        var tiles: Array<Tile> = Array(256){ Tile.grass }
        var grass: Tile = GrassTile(0)
        var rock: Tile = RockTile(1)
        var water: Tile = WaterTile(2)
        var flower: Tile = FlowerTile(3)
    }
}