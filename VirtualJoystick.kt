import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun VirtualJoystick(
    modifier: Modifier = Modifier,
    onMove: (normalizedX: Float, normalizedY: Float) -> Unit,
) {
    // Current offset of the joystick "thumb" relative to the center
    var thumbPosition by remember { mutableStateOf(Offset.Zero) }
    var isDragging by remember { mutableStateOf(false) }

    // Physical sizes for drawing
    val joystickRadius = 150f
    val thumbRadius = 50f

    Box(
        modifier =
            modifier
                .size(150.dp) // Total size of the joystick bounding box
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { isDragging = true },
                        onDragEnd = {
                            isDragging = false
                            thumbPosition = Offset.Zero
                            onMove(0f, 0f) // Stop movement on release
                        },
                        onDragCancel = {
                            isDragging = false
                            thumbPosition = Offset.Zero
                            onMove(0f, 0f)
                        },
                    ) { change, dragAmount ->
                        change.consume()
                        val newPosition = thumbPosition + dragAmount
                        val distance = newPosition.getDistance()

                        // ⚡ Bolt Performance Optimization:
                        // Avoid expensive trigonometric functions (atan2, cos, sin) in high-frequency drag events.
                        // Instead, use fast scalar multiplication to clamp the vector length.
                        // Expected Impact: Reduces CPU cycles during drag, preventing frame drops in the game loop.
                        thumbPosition =
                            if (distance > joystickRadius) {
                                val scale = joystickRadius / distance
                                Offset(
                                    x = newPosition.x * scale,
                                    y = newPosition.y * scale,
                                )
                            } else {
                                newPosition
                            }

                        // Normalize output from -1f to 1f for movement logic
                        val normalizedX = thumbPosition.x / joystickRadius
                        val normalizedY = thumbPosition.y / joystickRadius
                        onMove(normalizedX, normalizedY)
                    }
                },
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2, size.height / 2)

            // 1. Draw Joystick Base (Background)
            drawCircle(
                color = Color.DarkGray.copy(alpha = 0.5f),
                radius = joystickRadius,
                center = center,
            )

            // 2. Draw Joystick Border
            drawCircle(
                color = Color.Black.copy(alpha = 0.7f),
                radius = joystickRadius,
                center = center,
                style = Stroke(width = 4f),
            )

            // 3. Draw Thumb
            drawCircle(
                color = Color.LightGray,
                radius = thumbRadius,
                // Add the drag offset to center if dragging
                center = center + (if (isDragging) thumbPosition else Offset.Zero),
            )
        }
    }
}
