## 2026-07-03 - Math and Rendering Optimizations in Game Loop
**Learning:** Clamping vector lengths in high-frequency loops using `atan2`, `sin`, and `cos` is computationally expensive. Compose `Canvas` reallocates drawing objects (like `Stroke`) every frame if defined inline.
**Action:** Use scalar multiplication (`scale = maxRadius / currentDistance`) for vector clamping. Hoist immutable drawing objects out of the Compose Canvas draw phase (e.g., using `remember`) to avoid GC stutter.
