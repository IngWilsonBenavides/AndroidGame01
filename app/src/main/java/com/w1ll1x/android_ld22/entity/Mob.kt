package com.w1ll1x.android_ld22.entity

import com.w1ll1x.android_ld22.entity.particle.TextParticle
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.level.Level


open class Mob : Entity() {
    override var x: Int = 8
    override var y: Int = 8
    override var xr = 4
    override var yr = 3
    protected var walkDist: Int = 0
    protected var dir: Int = 0
    var hurtTime: Int = 0
    protected var xKnockback: Int = 0
    protected var yKnockback: Int = 0
    protected var health: Int = 10

    override fun tick() {
        if (health <= 0) {
            remove()
        }
        if (hurtTime > 0) hurtTime--
    }

    fun move(xa: Int, ya: Int): Boolean {
        if (xKnockback < 0) {
            move2(-1, 0)
            xKnockback++
        }
        if (xKnockback > 0) {
            move2(1, 0)
            xKnockback--
        }
        if (yKnockback < 0) {
            move2(0, -1)
            yKnockback++
        }
        if (yKnockback > 0) {
            move2(0, 1)
            yKnockback--
        }

        if (hurtTime > 0) return true

        if (xa != 0 || ya != 0) {
            walkDist++
            if (xa < 0) dir = 2
            if (xa > 0) dir = 3
            if (ya < 0) dir = 1
            if (ya > 0) dir = 0

            var stopped = true
            if (xa != 0 && move2(xa, 0)) stopped = false
            if (ya != 0 && move2(0, ya)) stopped = false

            return !stopped
        }
        return true
    }

    private fun move2(xa: Int, ya: Int): Boolean {
        require(!(xa != 0 && ya != 0)) { "Move2 can only move along one axis at a time!" }

        for (c in 0 until 4) {
            val xt = ((x + xa) + (c % 2 * 2 - 1) * xr) shr 4
            val yt = ((y + ya) + (c / 2 * 2 - 1) * yr) shr 4
            if (!level.getTile(xt, yt).mayPass(level, xt, yt, this)) {
                return false
            }
        }

        val wasInside = level.getEntities(x - xr, y - yr, x + xr, y + yr)
        val isInside = level.getEntities(x + xa - xr, y + ya - yr, x + xa + xr, y + ya + yr)

        isInside.removeAll(wasInside)
        for (e in isInside) {
            if (e === this) continue
            if (e.blocks(this)) {
                return false
            }
        }

        x += xa
        y += ya
        return true
    }

    override fun blocks(mob: Mob): Boolean {
        return true
    }

    override fun hurt(mob: Mob, damage: Int, attackDir: Int) {
        level.add(TextParticle("" + damage, x, y, Color.get(-1, 500, 500, 500)))
        health -= damage
        if (attackDir == 0)
            yKnockback = 6
        if (attackDir == 1)
            yKnockback = -6
        if (attackDir == 2)
            xKnockback = -6
        if (attackDir == 3)
            xKnockback = 6
        hurtTime = 10
    }

    fun findStartPos(level: Level) {
        while (true) {
            val x = random.nextInt(level.w)
            val y = random.nextInt(level.h)
            if (level.getTile(x, y).mayPass(level, x, y, this)) {
                this.x = x * 16 + 8
                this.y = y * 16 + 8
                return
            }
        }
    }
}