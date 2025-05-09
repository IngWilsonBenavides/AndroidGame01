package com.w1ll1x.android_ld22.entity

import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen



class Player : Mob() {
    private var walkDist = 0
    private var dir = 0

    override fun render(screen: Screen) {
        var xt = 0
        val yt = 14

        var flip1 = (walkDist shr 3) and 1
        var flip2 = (walkDist shr 3) and 1

        if (dir == 1) {
            xt += 2
        }
        if (dir > 1) {
            flip1 = 0
            flip2 = (walkDist shr 5) and 1
            if (dir == 2) {
                flip1 = 1
            }
            xt = 4 + ((walkDist shr 3) and 1) * 2
        }

        val xo = x - 8
        val yo = y - 12

        screen.render(xo + 8 * flip1, yo + 0, xt + yt * 32, Color.get(-1, 100, 220, 532), flip1)
        screen.render(xo + 8 - 8 * flip1, yo + 0, xt + 1 + yt * 32, Color.get(-1, 100, 220, 532), flip1)
        screen.render(xo + 8 * flip2, yo + 8, xt + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2)
        screen.render(xo + 8 - 8 * flip2, yo + 8, xt + 1 + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2)
    }
    fun move(xa: Int, ya: Int) {
        if (xa != 0 || ya != 0) {
            walkDist++;
            if (xa < 0) dir = 2;
            if (xa > 0) dir = 3;
            if (ya < 0) dir = 1;
            if (ya > 0) dir = 0;
        }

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