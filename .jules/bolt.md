## 2026-06-17 - Jetpack Compose Canvas Allocations
**Learning:** In Jetpack Compose, allocating immutable drawing objects (like `Color` or `Stroke`) inside the `Canvas` draw phase causes frequent heap allocations leading to garbage collection stutter, especially in 60fps game loops.
**Action:** Always hoist immutable drawing objects to top-level or object properties outside the Composable function.
