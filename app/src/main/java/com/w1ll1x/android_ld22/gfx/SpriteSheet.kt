package com.w1ll1x.android_ld22.gfx

import android.graphics.Bitmap

class SpriteSheet(image: Bitmap) {
    val width = image.width
    val height = image.height
    val pixels: IntArray = IntArray(width * height).also {
        image.getPixels(it, 0, width, 0, 0, width, height)
        for (i in it.indices) it[i] = (it[i] and 0xFF) / 64
    }
}