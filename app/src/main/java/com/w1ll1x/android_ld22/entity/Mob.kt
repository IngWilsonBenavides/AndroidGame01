package com.w1ll1x.android_ld22.entity

open class Mob : Entity() {
    override var x: Int = 8
    override var y: Int = 8
    protected var walkDist: Int = 0
    protected var dir: Int = 0

    open fun move(xa: Int, ya: Int) {
        if (xa != 0 || ya != 0) {
            walkDist++
            if (xa < 0) dir = 2
            if (xa > 0) dir = 3
            if (ya < 0) dir = 1
            if (ya > 0) dir = 0
        }

        if (xa != 0) move2(xa, 0)
        if (ya != 0) move2(0, ya)
    }

    private fun move2(xa: Int, ya: Int) {
        val xr = 4
        val yr = 2
        var mayPass = true
        var c = 0
        while (c < 4 && mayPass) {
            val xt = ((x + xa) + (c % 2 * 2 - 1) * xr) shr 4
            val yt = ((y + ya) + (c / 2 * 2 - 1) * yr) shr 4
            if (!level.getTile(xt, yt).mayPass(level, xt, yt, this)) {
                mayPass = false
            }
            c++
        }
        if (mayPass) {
            x += xa
            y += ya
        }
    }
}