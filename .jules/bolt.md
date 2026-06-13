## 2026-06-13 - Hoisting Compose Canvas Drawing Objects
**Learning:** Inside highly frequent loops like Jetpack Compose's `Canvas` `onDraw` block (especially when driven by drag gestures), creating new objects like `Color.copy()` or `Stroke()` causes unnecessary heap allocations leading to garbage collection jank.
**Action:** Always hoist immutable drawing objects (like Color, Stroke, etc.) out of the `Canvas` draw phase to top-level or remembered properties.
