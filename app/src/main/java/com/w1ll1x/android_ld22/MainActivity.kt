package com.w1ll1x.android_ld22

import android.app.Activity
import android.os.Bundle
import android.util.Log

class MainActivity : Activity() {
    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        gameView = GameView(this)
        setContentView(gameView)
        Log.i("MiApp", "hola mundo")  // opcional: log aquí
    }

    override fun onPause() {
        super.onPause()
        gameView.running = false
    }

    override fun onResume() {
        super.onResume()
        // el SurfaceView recreará el hilo en surfaceCreated()
    }
}
