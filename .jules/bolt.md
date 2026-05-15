## 2024-05-24 - Canvas Draw Phase Allocations
**Learning:** Instantiating objects like `Color` via `copy()` or `Stroke` directly inside a Compose `Canvas` draw phase creates unnecessary object allocations on every frame (60fps), which can cause GC stuttering in the game loop.
**Action:** Always hoist immutable drawing objects (like `Color` instances and `Stroke` configurations) out of the `Canvas` draw phase to top-level or `remember` blocks.
