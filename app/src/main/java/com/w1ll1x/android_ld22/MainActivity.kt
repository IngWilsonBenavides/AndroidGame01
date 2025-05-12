package com.w1ll1x.android_ld22

import InputHandler
import android.content.Intent
import android.os.Bundle
import com.w1ll1x.android_ld22.level.levelgen.NoiseMap
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        const val TYPE_GAME    = "GameView"
        const val TYPE_NOISE   = "NoiseMap"
    }

    private val typeActivity: String = TYPE_GAME

    private lateinit var gameView: GameView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        when (typeActivity) {
            TYPE_GAME -> {
                val container = FrameLayout(this).apply {
                    layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                }

                val gamePadView = LayoutInflater.from(this)
                    .inflate(R.layout.virtual_gamepad_layout, container, false)

                val inputHandler = InputHandler(gamePadView)

                gameView = GameView(this, inputHandler)
                container.addView(gameView,
                    FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                )
                container.addView(gamePadView)

                setContentView(container)
            }

            TYPE_NOISE -> {
                val noiseView = NoiseMap(this, w = 256, h = 256)
                setContentView(noiseView)
            }

            else -> throw IllegalArgumentException("Unknown type: $typeActivity")
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (::gameView.isInitialized) {
            gameView.onFocusChange(hasFocus)
        }
    }
}