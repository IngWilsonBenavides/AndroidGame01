package com.w1ll1x.android_ld22

import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.ImageButton

class InputHandler(rootView: View) {

    init {
        // mapea cada botón a su nombre y a la acción correspondiente
        val map = mapOf(
            R.id.btnUp    to Pair("UP", { pressed: Boolean -> InputState.up = pressed }),
            R.id.btnDown  to Pair("DOWN", { pressed: Boolean -> InputState.down = pressed }),
            R.id.btnLeft  to Pair("LEFT", { pressed: Boolean -> InputState.left = pressed }),
            R.id.btnRight to Pair("RIGHT", { pressed: Boolean -> InputState.right = pressed })
        )

        map.forEach { (id, pair) ->
            val (name, action) = pair
            val btn = rootView.findViewById<ImageButton>(id)
            btn.setOnTouchListener { v, ev ->
                when (ev.action) {
                    MotionEvent.ACTION_DOWN -> {
                        v.isPressed = true
                        Log.i("GameView", name)
                        action(true)
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        v.isPressed = false
                        action(false)
                        v.performClick()
                    }
                }
                true
            }
        }
    }
}