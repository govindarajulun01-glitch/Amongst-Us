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
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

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

                        // Constrain thumb within the bounds of the outer joystick radius
                        thumbPosition =
                            if (distance > joystickRadius) {
                                val angle = atan2(newPosition.y, newPosition.x)
                                Offset(
                                    x = cos(angle) * joystickRadius,
                                    y = sin(angle) * joystickRadius,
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
        // ⚡ Bolt Performance Optimization:
        // Hoisted immutable drawing objects out of the draw phase
        // to prevent frequent heap allocations and GC stutter during the 60fps game loop.
        val baseColor = remember { Color.DarkGray.copy(alpha = 0.5f) }
        val borderColor = remember { Color.Black.copy(alpha = 0.7f) }
        val borderStroke = remember { Stroke(width = 4f) }

        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2, size.height / 2)

            // 1. Draw Joystick Base (Background)
            drawCircle(
                color = baseColor,
                radius = joystickRadius,
                center = center,
            )

            // 2. Draw Joystick Border
            drawCircle(
                color = borderColor,
                radius = joystickRadius,
                center = center,
                style = borderStroke,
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
