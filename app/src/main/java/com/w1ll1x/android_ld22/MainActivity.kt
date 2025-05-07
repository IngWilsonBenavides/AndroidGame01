package com.w1ll1x.android_ld22

import android.app.Activity
import android.os.Bundle

class MainActivity : Activity() {
    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        gameView = GameView(this)
        setContentView(gameView)
    }

    override fun onPause() {
        super.onPause()
        gameView.running = false
    }

    override fun onResume() {
        super.onResume()
        // El SurfaceView llamará a surfaceCreated() y arrancará el hilo
    }
}
