package com.w1ll1x.android_ld22

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var gameView: GameView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val container = FrameLayout(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        gameView = GameView(this)
        container.addView(
            gameView, FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        )

        val gamePadView = LayoutInflater.from(this)
            .inflate(R.layout.virtual_gamepad_layout, container, false)
        container.addView(gamePadView)

        InputHandler(gamePadView)

        setContentView(container)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        Log.i("GameView", "window focus changed: $hasFocus")

        if (::gameView.isInitialized) {
            gameView.onFocusChange(gameView, hasFocus)
        }
    }
}
