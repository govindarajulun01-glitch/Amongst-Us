## 2026-06-03 - Compose Canvas Object Allocation
**Learning:** Creating new instances of `Color` or `Stroke` inside a Compose `Canvas` draw loop (like `Color.copy()`) causes frequent heap allocations. Since `Canvas` redraws very often (e.g., 60fps), this triggers garbage collection (GC) stutter, degrading performance in the game loop.
**Action:** Always hoist immutable drawing objects (like `Color` and `Stroke`) out of the `Canvas` draw phase (e.g., to top-level properties or `remember`) to avoid reallocation on every frame.
