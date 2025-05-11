package com.w1ll1x.android_ld22.entity

import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level
import java.util.Random

open class Entity {
    protected val random: Random = Random()
    open var x: Int = 0
    open var y: Int = 0
    open var xr = 6
    open var yr = 6
    var removed: Boolean = false
    lateinit var level: Level

    open fun render(screen: Screen) {
    }

    open fun tick() {
    }

    fun remove() {
        removed = true
    }

    fun init(level: Level) {
        this.level = level
    }

    fun intersects(x0: Int, y0: Int, x1: Int, y1: Int): Boolean {
        return !(x + xr < x0 || y + yr < y0 || x - xr > x1 || y - yr > y1)
    }

    open fun blocks(mob: Mob): Boolean {
        return false
    }

    open fun hurt(mob: Mob, damage: Int, attackDir: Int) {}
}