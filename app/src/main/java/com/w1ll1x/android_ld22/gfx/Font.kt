package com.w1ll1x.android_ld22.gfx

import java.util.Locale

class Font {
    fun draw(msg: String, screen: Screen, x: Int, y: Int) {
        var upperMsg = msg.uppercase(Locale.getDefault())
        for (i in 0 until upperMsg.length) {
            val ix = chars.indexOf(upperMsg[i])
            if (ix >= 0) {
                screen.setTile(x + i, y, ix + 29 * 32, 5, 0)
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