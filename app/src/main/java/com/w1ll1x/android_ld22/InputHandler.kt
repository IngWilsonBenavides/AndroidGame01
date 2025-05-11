import android.annotation.SuppressLint
import android.util.Log
import android.view.MotionEvent
import android.view.View
import android.widget.ImageButton
import com.w1ll1x.android_ld22.R

@SuppressLint("ClickableViewAccessibility")
class InputHandler(rootView: View) {
    fun releaseAll() {
        up = false; down = false; left = false; right = false
    }

    var up = false
    var down = false
    var left = false
    var right = false
    var attack = false

    init {
        val map = mapOf(
            R.id.btnUp to ::up,
            R.id.btnDown to ::down,
            R.id.btnLeft to ::left,
            R.id.btnRight to ::right,
            R.id.btnA to ::attack
        )
        map.forEach { (id, prop) ->
            val btn = rootView.findViewById<ImageButton>(id)
            btn.setOnTouchListener { v, ev ->
                when (ev.action) {
                    MotionEvent.ACTION_DOWN -> {
                        prop.set(true)
                        v.isPressed = true
                        //Log.d("GameView", "gamepad click")
                    }
                    MotionEvent.ACTION_UP,
                    MotionEvent.ACTION_CANCEL -> {
                        prop.set(false)
                        v.isPressed = false
                        v.performClick()
                    }
                }
                true
            }
        }
    }
}
