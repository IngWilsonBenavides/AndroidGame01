package com.w1ll1x.android_ld22.entity

class Player : Mob() {
    fun move(xa: Int, ya: Int) {
        if (xa != 0 && ya != 0) {
            move(xa, 0)
            move(0, ya)
            return
        }

        val xr = 4
        val yr = 2
        var mayPass = true

        for (c in 0 until 4) {
            if (!mayPass) break

            val xt = ((x + xa) + ((c % 2 * 2 - 1) * xr)) shr 4
            val yt = ((y + ya) + ((c / 2 * 2 - 1) * yr)) shr 4

            if (!level.getTile(xt, yt).mayPass(level, xt, yt, this)) {
                mayPass = false
            }
        }

        if (mayPass) {
            x += xa
            y += ya
        }
    }

}