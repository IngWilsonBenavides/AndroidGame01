package com.w1ll1x.android_ld22.gfx

import java.util.Locale

class Font {
    fun draw(msg: String, screen: Screen, x: Int, y: Int) {
        var msg = msg
        msg = msg.uppercase(Locale.getDefault())
        for (i in 0 until msg.length) {
            val ix = chars.indexOf(msg[i])
            if (ix >= 0) {
                screen.setTile(x + i, y, ix + 30 * 32, (5 + 5 * 6 + 5 * 36) * 256 * 256 * 256, 0)
            }
        }
    }

    companion object {
        private const val chars = "" +  //
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ      " +  //
                "0123456789.,!?'\"-+=/\\%()<>:;     " +  //
                ""
    }
}