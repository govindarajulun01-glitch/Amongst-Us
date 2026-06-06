
## 2026-06-06 - Hoist immutable drawing objects out of Canvas
**Learning:** For Jetpack Compose performance, allocating immutable drawing objects (like Color and Stroke) inside the Canvas draw phase causes frequent heap allocations and garbage collection stutter during the 60fps game loop.
**Action:** Always hoist immutable drawing objects out of the Canvas draw phase to top-level properties or remember them.
