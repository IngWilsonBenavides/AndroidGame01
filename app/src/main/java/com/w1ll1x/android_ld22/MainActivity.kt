package com.w1ll1x.android_ld22

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup

class MainActivity : Activity() {
    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Crear GameView y escalar según SCALE
        gameView = GameView(this)
        val scale = GameView.SCALE
        gameView.layoutParams = ViewGroup.LayoutParams(
            GameView.WIDTH * scale,
            GameView.HEIGHT * scale
        )

        setContentView(gameView)
    }

    override fun onPause() {
        super.onPause()
        gameView.running = false
    }

    override fun onResume() {
        super.onResume()
        // SurfaceView reinicia hilo en surfaceCreated()
    }
}