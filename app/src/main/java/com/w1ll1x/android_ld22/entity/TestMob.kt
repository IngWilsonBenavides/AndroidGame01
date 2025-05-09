package com.w1ll1x.android_ld22.entity

import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen

class TestMob : Mob() {
    private var xa = 0
    private var ya = 0
    override var x = 32
    override var y = 32
    private val shirtColor: Int = random.nextInt(6) * 100 + random.nextInt(6) * 10 + random.nextInt(6)

    override fun tick() {
        if (!move(xa, ya) || random.nextInt(40) == 0) {
            //xa = random.nextInt(3) - 1
            //ya = random.nextInt(3) - 1
        }
    }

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
            flip2 = (walkDist shr 4) and 1
            if (dir == 2) {
                flip1 = 1
            }
            xt = 4 + ((walkDist shr 3) and 1) * 2
        }

        val xo = x - 8
        val yo = y - 11

        screen.render(xo + 8 * flip1, yo + 0, xt + yt * 32, Color.get(-1, 100, shirtColor, 532), flip1);
        screen.render(xo + 8 - 8 * flip1, yo + 0, xt + 1 + yt * 32, Color.get(-1, 100, shirtColor, 532), flip1);
        screen.render(xo + 8 * flip2, yo + 8, xt + (yt + 1) * 32, Color.get(-1, 100, shirtColor, 532), flip2);
        screen.render(xo + 8 - 8 * flip2, yo + 8, xt + 1 + (yt + 1) * 32, Color.get(-1, 100, shirtColor, 532), flip2);
    }

    override fun blocks(mob: Mob): Boolean {
        return true
    }
}