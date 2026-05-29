## 2024-05-24 - Compose Canvas Reallocation Overhead
**Learning:** Instantiating immutable objects (like `Color` or `Stroke`) inside Compose's `Canvas` draw phase creates significant heap allocations because the draw phase executes frequently (e.g., at 60fps during dragging animations). This causes frequent garbage collection and UI stutter.
**Action:** Always hoist immutable drawing objects to top-level properties or wrap them in `remember` blocks to ensure they are instantiated only once.
