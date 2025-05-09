package com.w1ll1x.android_ld22.entity

import InputHandler
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Screen


class Player(private val input: InputHandler) : Mob() {

    override var x = 16
    override var y = 16
    override fun tick() {
        var xa = 0
        var ya = 0

        if (input.up) ya--
        if (input.down) ya++
        if (input.left) xa--
        if (input.right) xa++
        move(xa, ya)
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

        screen.render(xo + 8 * flip1, yo + 0, xt + yt * 32, Color.get(-1, 100, 220, 532), flip1)
        screen.render(xo + 8 - 8 * flip1, yo + 0, xt + 1 + yt * 32, Color.get(-1, 100, 220, 532), flip1)
        screen.render(xo + 8 * flip2, yo + 8, xt + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2)
        screen.render(xo + 8 - 8 * flip2, yo + 8, xt + 1 + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2)
    }
}