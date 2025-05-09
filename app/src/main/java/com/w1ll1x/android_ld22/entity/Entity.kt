package com.w1ll1x.android_ld22.entity

import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level

open class Entity {
    var x: Int = 0
    var y: Int = 0
    var removed: Boolean = false
    lateinit var level: Level

    open fun render(screen: Screen) {
    }

    fun remove() {
        removed = true
    }

    fun init(level: Level) {
        this.level = level
    }
}