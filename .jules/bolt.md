## 2026-06-08 - Canvas Recomposition Optimization
**Learning:** In Jetpack Compose, calling functions like `Color.copy` or instantiating `Stroke` objects inside a `Canvas` `onDraw` loop leads to unnecessary heap allocations during each frame (60fps), which causes garbage collection stutter.
**Action:** Always hoist immutable drawing objects (like Color, Stroke, Paint) out of the Canvas draw phase to file-level or remembered properties.
