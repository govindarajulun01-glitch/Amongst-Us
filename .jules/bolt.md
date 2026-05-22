## 2024-05-24 - Compose Canvas Drawing Optimization
**Learning:** For Jetpack Compose performance, always hoist immutable drawing objects (like Color and Stroke) out of the Canvas draw phase to avoid frequent heap allocations and garbage collection stutter.
**Action:** Extract objects like `Color( ... )`, `.copy(...)`, and `Stroke(...)` to top-level or static scopes before they enter the `Canvas { ... }` drawing block.
