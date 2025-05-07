package com.w1ll1x.android_ld22

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Rect
import android.util.AttributeSet
import android.view.View

/**
 * Custom View that displays the first 8x8 pixels (letter F) of the sprite sheet.
 * Uses pre-allocated objects to avoid GC during onDraw.
 */
class GameView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyle: Int = 0
) : View(context, attrs, defStyle) {
    companion object {
        private const val TILE_SIZE_PX = 1 * 8
        private const val SCALE = 40  // adjust visible scale
    }

    // Load without scaling: place icons_empty.png in drawable-nodpi/
    private val spriteSheet: Bitmap = BitmapFactory.decodeResource(
        resources, R.drawable.icons_empty
    )

    // Crop original 8x8 region (no density scaling applied)
    private val tile8x8: Bitmap = Bitmap.createBitmap(
        spriteSheet,
        0, 0,
        TILE_SIZE_PX, TILE_SIZE_PX
    )

    // Pre-scale once in memory
    private val scaledTile: Bitmap = Bitmap.createScaledBitmap(
        tile8x8,
        TILE_SIZE_PX * SCALE,
        TILE_SIZE_PX * SCALE,
        false
    )

    // Pre-allocate destination Rect
    private val destRect = Rect()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        // Fill background black
        canvas.drawColor(0xFF000000.toInt())

        // Compute centered position
        val left = (width - scaledTile.width) / 2
        val top = (height - scaledTile.height) / 2
        destRect.set(
            left,
            top,
            left + scaledTile.width,
            top + scaledTile.height
        )

        // Draw the pre-scaled bitmap
        canvas.drawBitmap(scaledTile, /* src */ null, destRect, /* paint */ null)
    }
}
