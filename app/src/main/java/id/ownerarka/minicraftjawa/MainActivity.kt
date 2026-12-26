
package id.ownerarka.minicraftjawa

import android.app.Activity
import android.os.Bundle
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Color
import android.view.MotionEvent
import android.view.View

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(GameView())
    }
}

class GameView : View {
    private val paint = Paint()
    private var playerX = 4
    private var playerY = 3

    constructor(context: android.content.Context) : super(context)

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.rgb(135, 206, 235))

        val size = 70f
        val startX = width / 2f - 350f
        val startY = height / 2f - 210f

        for (y in 0..5) {
            for (x in 0..9) {
                paint.color = if ((x + y) % 3 == 0)
                    Color.rgb(45, 135, 65)
                else
                    Color.rgb(105, 180, 75)

                canvas.drawRect(
                    startX + x * size,
                    startY + y * size,
                    startX + (x + 1) * size,
                    startY + (y + 1) * size,
                    paint
                )
            }
        }

        paint.color = Color.rgb(245, 190, 75)
        canvas.drawRect(
            startX + playerX * size + 12,
            startY + playerY * size + 12,
            startX + playerX * size + 58,
            startY + playerY * size + 58,
            paint
        )

        paint.color = Color.BLACK
        paint.textSize = 28f
        canvas.drawText("MINICRAFT JAWA - OWNER ARKA", 20f, 40f, paint)
        canvas.drawText("Sentuh layar untuk bergerak", 20f, 75f, paint)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            if (event.x < width / 2) {
                playerX = (playerX - 1).coerceAtLeast(0)
            } else {
                playerX = (playerX + 1).coerceAtMost(9)
            }
            invalidate()
            return true
        }
        return true
    }
}
