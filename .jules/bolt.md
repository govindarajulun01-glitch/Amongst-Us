## 2024-05-15 - Hoisting Canvas Drawing Objects
**Learning:** Instantiating objects like `Color` and `Stroke` inside a Compose `Canvas` block causes frequent heap allocations on every frame, leading to garbage collection stutter and degraded performance in the game loop.
**Action:** Always hoist immutable drawing objects out of the Canvas draw phase to top-level properties or `remember` blocks.