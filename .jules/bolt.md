## 2026-06-15 - Hoisting Compose Drawing Objects
**Learning:** In Jetpack Compose, immutable drawing objects like `Color.copy()` and `Stroke` can cause frequent heap allocations and GC stutter if placed inside the `Canvas` `onDraw` phase, as it executes repeatedly on every frame.
**Action:** Always hoist immutable drawing objects (like Color, Stroke, Path, etc.) out of the Canvas draw phase and store them as top-level properties or remembered state.
