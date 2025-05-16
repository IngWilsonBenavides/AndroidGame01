package com.w1ll1x.android_ld22.entity

import InputHandler
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Font
import com.w1ll1x.android_ld22.gfx.Screen
import com.w1ll1x.android_ld22.level.Level


class Player(private val input: InputHandler) : Mob() {

    override var x = 24
    override var y = 24
    private var wasAttacking = false
    private var attackTime = 0
    private var attackDir = 0
    override fun tick() {
        super.tick()
        var xa = 0
        var ya = 0

        if (input.up) ya--
        if (input.down) ya++
        if (input.left) xa--
        if (input.right) xa++
        move(xa, ya)

        if (input.attack) {
            if (!wasAttacking) attack()
            wasAttacking = true
        } else {
            wasAttacking = false
        }

        if (attackTime > 0) attackTime--
    }

    private fun attack() {
        walkDist += 8
        attackDir = dir
        attackTime = 5
        when (dir) {
            0 -> hurt(level.getEntities(x - 8, y + 4, x + 8, y + 12))
            1 -> hurt(level.getEntities(x - 8, y - 12, x + 8, y - 4))
            3 -> hurt(level.getEntities(x + 4, y - 8, x + 12, y + 8))
            2 -> hurt(level.getEntities(x - 12, y - 8, x - 4, y + 8))
        }
    }

    private fun hurt(entities: List<Entity>) {
        for (e in entities) {
            if (e !== this) {
                if (e != this) e.hurt(this, random.nextInt(4) + 1, attackDir);
            }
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

        val label = "p00"
        val textWidth = label.length * 8
        val px = x - textWidth / 2
        val py = y - 17
        Font.draw(label, screen, px - 1, py, Color.get(-1, 0, 0, 0))
        Font.draw(label, screen, px, py - 1, Color.get(-1, 0, 0, 5))

        val xo = x - 8
        val yo = y - 11

        if (attackTime > 0 && attackDir == 1) {
            screen.render(xo + 0, yo - 4, 6 + 13 * 32, Color.get(-1, 555, 555, 555), 0);
            screen.render(xo + 8, yo - 4, 6 + 13 * 32, Color.get(-1, 555, 555, 555), 1);
        }

        screen.render(xo + 8 * flip1, yo + 0, xt + yt * 32, Color.get(-1, 100, 220, 532), flip1);
        screen.render(xo + 8 - 8 * flip1, yo + 0, xt + 1 + yt * 32, Color.get(-1, 100, 220, 532), flip1);
        screen.render(xo + 8 * flip2, yo + 8, xt + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2);
        screen.render(xo + 8 - 8 * flip2, yo + 8, xt + 1 + (yt + 1) * 32, Color.get(-1, 100, 220, 532), flip2);
        if (attackTime > 0 && attackDir == 2) {
            screen.render(xo - 4, yo, 7 + 13 * 32, Color.get(-1, 555, 555, 555), 1);
            screen.render(xo - 4, yo + 8, 7 + 13 * 32, Color.get(-1, 555, 555, 555), 3);
        }
        if (attackTime > 0 && attackDir == 3) {
            screen.render(xo + 8 + 4, yo, 7 + 13 * 32, Color.get(-1, 555, 555, 555), 0);
            screen.render(xo + 8 + 4, yo + 8, 7 + 13 * 32, Color.get(-1, 555, 555, 555), 2);
        }
        if (attackTime > 0 && attackDir == 0) {
            screen.render(xo + 0, yo + 8 + 4, 6 + 13 * 32, Color.get(-1, 555, 555, 555), 2);
            screen.render(xo + 8, yo + 8 + 4, 6 + 13 * 32, Color.get(-1, 555, 555, 555), 3);
        }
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