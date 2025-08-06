package com.w1ll1x.android_ld22.entity.particle

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Font
import com.w1ll1x.android_ld22.gfx.Screen

class TextParticle(
    private val msg: String,
    x: Int,
    y: Int,
    private val col: Int
) : Entity() {

    private var time = 0
    private var xa = random.nextGaussian() * 0.3
    private var ya = random.nextGaussian() * 0.15
    private var za = random.nextFloat().toDouble() * 0.7 + 1.0

    private var xx = x.toDouble()
    private var yy = y.toDouble()
    private var zz = 8.0

    init {
        this.x = x
        this.y = y
    }

    override fun tick() {
        time++
        if (time > 60) {
            remove()
        }
        xx += xa
        yy += ya
        zz += za
        if (zz < 0) {
            zz = 0.0
            za *= -0.5
            xa *= 0.6
            ya *= 0.6
        }
        za -= 0.15
        x = xx.toInt()
        y = yy.toInt()
    }

    override fun render(screen: Screen) {
        Font.draw(msg, screen, x - msg.length * 4, y, Color.get(-1, 0, 0, 0))
        Font.draw(
            msg, screen, x - msg.length * 4 + 1,
            y - zz.toInt() + 1,
            Color.get(-1, 0, 0, 0)
        )
        Font.draw(
            msg,
            screen,
            x - msg.length * 4,
            y - zz.toInt(),
            col
        )
    }
}
