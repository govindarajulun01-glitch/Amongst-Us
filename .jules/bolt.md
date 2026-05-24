## 2024-05-24 - Canvas Object Allocation
**Learning:** For Jetpack Compose performance, always hoist immutable drawing objects (like Color and Stroke) out of the Canvas draw phase. If defined inside `Canvas {}` or `drawCircle()`, they create object allocations on every frame (60fps), leading to heap bloat and GC stutter.
**Action:** Define static/immutable `Color`, `Stroke`, `Path`, and `Brush` as top-level properties or in a companion object outside of the Composable function.
