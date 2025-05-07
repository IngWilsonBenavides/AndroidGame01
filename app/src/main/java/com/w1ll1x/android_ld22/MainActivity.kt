package com.w1ll1x.android_ld22

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup

class MainActivity : Activity() {
    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Crea el GameView
        gameView = GameView(this)

        // 2. Opcional: establece un scale (2×) igual que en tu JFrame Java
        val scale = 2
        gameView.layoutParams = ViewGroup.LayoutParams(
            GameView.WIDTH * scale,
            GameView.HEIGHT * scale
        )

        // 3. Fija el GameView como contenido
        setContentView(gameView)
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
