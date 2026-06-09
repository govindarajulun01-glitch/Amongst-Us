## 2026-06-09 - Hoisting Immutable Drawing Objects
**Learning:** In Jetpack Compose, allocating immutable drawing objects (like `Color.copy()` or `Stroke()`) inside the `Canvas` draw phase causes frequent heap allocations leading to garbage collection stutter, as the phase runs on every frame.
**Action:** Always hoist immutable drawing objects out of the `Canvas` scope, wrapping them in `remember` to allocate them only once.
