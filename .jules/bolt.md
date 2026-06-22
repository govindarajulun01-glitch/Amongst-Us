## 2026-06-22 - Optimize vector clamping in high-frequency loops
**Learning:** In high-frequency loops like Compose drag gestures or game loops, trigonometric functions (`atan2`, `cos`, `sin`) can cause computational bottlenecks.
**Action:** When clamping vector lengths, use scalar multiplication (`scale = maxRadius / currentDistance`) to improve performance. Also, hoist immutable drawing objects (like `Color` and `Stroke`) out of the Canvas draw phase to avoid frequent heap allocations.
