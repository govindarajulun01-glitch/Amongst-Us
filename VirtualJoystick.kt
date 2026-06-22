import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
@Composable
fun VirtualJoystick(
    modifier: Modifier = Modifier,
    onMove: (normalizedX: Float, normalizedY: Float) -> Unit
) {
    // Current offset of the joystick "thumb" relative to the center
    var thumbPosition by remember { mutableStateOf(Offset.Zero) }
    var isDragging by remember { mutableStateOf(false) }

    // Physical sizes for drawing
    val joystickRadius = 150f
    val thumbRadius = 50f

    // Performance optimization: Hoist immutable drawing objects out of the Canvas draw phase
    // to avoid frequent heap allocations and garbage collection stutter during render loops.
    // Note: Since Color is an inline value class (wrapping a primitive ULong) in Compose,
    // using `remember` here would force boxing and actually slightly decrease performance.
    // Only the Stroke object truly benefits from `remember`.
    val baseColor = Color.DarkGray.copy(alpha = 0.5f)
    val borderColor = Color.Black.copy(alpha = 0.7f)
    val borderStroke = remember { Stroke(width = 4f) }
    val thumbColor = Color.LightGray

    Box(
        modifier = modifier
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
                    }
                ) { change, dragAmount ->
                    change.consume()
                    val newPosition = thumbPosition + dragAmount
                    val distance = newPosition.getDistance()

                    // Constrain thumb within the bounds of the outer joystick radius
                    thumbPosition = if (distance > joystickRadius) {
                        // Performance optimization: Avoid expensive trigonometric functions (atan2, cos, sin)
                        // in high-frequency drag loops by using scalar multiplication instead.
                        val scale = joystickRadius / distance
                        Offset(
                            x = newPosition.x * scale,
                            y = newPosition.y * scale
                        )
                    } else {
                        newPosition
                    }

                    // Normalize output from -1f to 1f for movement logic
                    val normalizedX = thumbPosition.x / joystickRadius
                    val normalizedY = thumbPosition.y / joystickRadius
                    onMove(normalizedX, normalizedY)
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2, size.height / 2)

            // 1. Draw Joystick Base (Background)
            drawCircle(
                color = baseColor,
                radius = joystickRadius,
                center = center
            )

            // 2. Draw Joystick Border
            drawCircle(
                color = borderColor,
                radius = joystickRadius,
                center = center,
                style = borderStroke
            )

            // 3. Draw Thumb
            drawCircle(
                color = thumbColor,
                radius = thumbRadius,
                // Add the drag offset to center if dragging
                center = center + (if (isDragging) thumbPosition else Offset.Zero)
            )
        }
    }
}
