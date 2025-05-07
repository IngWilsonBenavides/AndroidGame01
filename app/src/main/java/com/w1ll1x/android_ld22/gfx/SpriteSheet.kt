package com.w1ll1x.android_ld22.gfx

import android.graphics.Bitmap

class SpriteSheet(image: Bitmap) {
    val width: Int = image.width
    val height: Int = image.height
    val pixels: IntArray = IntArray(width * height).also { buffer ->
        image.getPixels(buffer, 0, width, 0, 0, width, height)
    }
}