## 2024-05-18 - Hoisting Immutable Objects out of Jetpack Compose Canvas
**Learning:** For Jetpack Compose performance, always hoist immutable drawing objects (like `Color.copy(...)` and `Stroke(...)`) out of the Canvas draw phase to avoid frequent heap allocations and garbage collection stutter during the 60fps game loop.
**Action:** When implementing rendering logic in `Canvas`, extract immutable configurations to top-level properties or wrap them in `remember` if they depend on composable state.
