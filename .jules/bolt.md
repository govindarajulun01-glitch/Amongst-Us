## 2026-06-05 - Jetpack Compose Canvas Allocation
**Learning:** In Jetpack Compose, immutable drawing objects like `Color` and `Stroke` allocated inside the `Canvas` draw phase cause frequent heap allocations and garbage collection stutter.
**Action:** Always hoist immutable drawing objects out of the Canvas block to top-level properties or wrap them in `remember`.
