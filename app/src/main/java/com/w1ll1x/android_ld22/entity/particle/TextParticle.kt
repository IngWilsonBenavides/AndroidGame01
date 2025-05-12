package com.w1ll1x.android_ld22.entity.particle

import com.w1ll1x.android_ld22.entity.Entity
import com.w1ll1x.android_ld22.gfx.Font
import com.w1ll1x.android_ld22.gfx.Screen

class TextParticle(
    private val msg: String,
    x: Int,
    y: Int,
    private val col: Int
) : Entity() {

    private var time = 0
    private var xa: Double = 0.0
    private var ya: Double = 0.0
    private var za: Double = 0.0
    private var xx: Double = 0.0
    private var yy: Double = 0.0
    private var zz: Double = 0.0

    init {
        this.x = x
        this.y = y
        xx = x.toDouble()
        yy = y.toDouble()
        zz = 8.0
        xa = random.nextGaussian()
        ya = random.nextGaussian()
        za = random.nextFloat().toDouble()
    }

    override fun tick() {
        time++
        if (time > 30) {
            remove()
        }
        xx += xa
        yy += ya
        zz += za
        za -= 0.1
        x = xx.toInt()
        y = yy.toInt()
    }

    override fun render(screen: Screen) {
        Font.draw(msg, screen, x - msg.length * 4 + 4, y - zz.toInt(), col)
    }
}
