## 2026-06-14 - Hoisting Canvas Drawing Objects
**Learning:** In Jetpack Compose, defining immutable drawing objects like `Color.copy()` and `Stroke()` inside the `Canvas` draw phase causes repeated heap allocations on every frame. This triggers frequent garbage collection and leads to noticeable stuttering during continuous interactions, such as virtual joystick dragging.
**Action:** Always hoist immutable drawing objects out of the `Canvas` draw phase (e.g., to file-level `private val` constants) to eliminate unnecessary continuous reallocations and preserve smooth 60fps performance.
