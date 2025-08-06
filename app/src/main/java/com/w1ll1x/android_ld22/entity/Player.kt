package com.w1ll1x.android_ld22.entity

import InputHandler
import com.w1ll1x.android_ld22.gfx.Color
import com.w1ll1x.android_ld22.gfx.Font
import com.w1ll1x.android_ld22.gfx.Screen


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
            0 -> hurt(x - 8, y + 4, x + 8, y + 12)
            1 -> hurt(x - 8, y - 12, x + 8, y - 4)
            3 -> hurt(x + 4, y - 8, x + 12, y + 8)
            2 -> hurt(x - 12, y - 8, x - 4, y + 8)
        }

        var xt = x shr 4
        var yt = y shr 4
        if (attackDir == 0)
            yt = (y + 8) shr 4
        if (attackDir == 1)
            yt = (y - 8) shr 4
        if (attackDir == 2)
            xt = (x - 8) shr 4
        if (attackDir == 3)
            xt = (x + 8) shr 4

        if (xt >= 0 && yt >= 0 && xt < level.w && yt < level.h) {
            level.getTile(xt, yt).hurt(level, xt, yt, this, random.nextInt(4) + 1, attackDir)
        }
    }

    private fun hurt(x0: Int, y0: Int, x1: Int, y1: Int) {
        val xt0 = x0 shr 4
        val yt0 = y0 shr 4
        val xt1 = x1 shr 4
        val yt1 = y1 shr 4

        for (y in yt0..yt1) {
            for (x in xt0..xt1) {
                if (x >= 0 && y >= 0 && x < level.w && y < level.h) {
                    level.getTile(x, y).hurt(level, x, y, this, random.nextInt(4) + 1, attackDir)
                }
            }
        }

        val entities = level.getEntities(x0, y0, x1, y1)
        for (e in entities) {
            if (e !== this) {
                e.hurt(this, random.nextInt(4) + 1, attackDir)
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

        val label = "p0"
        val textWidth = label.length * 8
        val px = x - textWidth / 2
        val py = y - 17
        Font.draw(label, screen, px - 1, py + 1, Color.get(-1, 0, 0, 1))
        Font.draw(label, screen, px, py, Color.get(-1, 0, 0, 5))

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
}