package com.w1ll1x.android_ld22.gfx

import android.graphics.Bitmap

class SpriteSheet(image: Bitmap) {
    val width: Int = image.width
    val height: Int = image.height
    val pixels: IntArray = IntArray(width * height).also { buf ->
        image.getPixels(buf, 0, width, 0, 0, width, height)
        // aplicar máscara &64 a cada píxel
        for (i in buf.indices) buf[i] = (buf[i] and 0xff) and 64
    }
}