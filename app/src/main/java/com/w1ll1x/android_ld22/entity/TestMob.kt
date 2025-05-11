package com.w1ll1x.android_ld22.entity

import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen

class TestMob : Mob() {
    private var xa = 0
    private var ya = 0
    override var x = random.nextInt(64 * 16)
    override var y = random.nextInt(64 * 16)
    private val shirtColor: Int = random.nextInt(6) * 100 + random.nextInt(6) * 10 + random.nextInt(6)

    override fun tick() {
        super.tick()
        if (!move(xa, ya) || random.nextInt(40) == 0) {
            xa = (random.nextInt(3) - 1) * random.nextInt(4) / 3
            ya = (random.nextInt(3) - 1) * random.nextInt(4) / 3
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

        var col = Color.get(-1, 100, shirtColor, 532)
        if (hurtTime > 0) {
            col = Color.get(-1, 555, 555, 555)
        }

        screen.render(xo + 8 * flip1,     yo,      xt + yt * 32, col, flip1)
        screen.render(xo + 8 - 8 * flip1, yo,      xt + 1 + yt * 32, col, flip1)
        screen.render(xo + 8 * flip2,     yo + 8,  xt + (yt + 1) * 32, col, flip2)
        screen.render(xo + 8 - 8 * flip2, yo + 8,  xt + 1 + (yt + 1) * 32, col, flip2)
    }
}