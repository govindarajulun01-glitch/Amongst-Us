## 2026-06-20 - Compose Canvas Vector & Recomposition Optimization
**Learning:** Using trigonometric functions (`atan2`, `cos`, `sin`) for vector clamping in high-frequency drag loops and instantiating drawing objects (`Stroke`, `.copy()`) inside the Compose `Canvas` draw phase causes expensive computation overhead and frequent heap allocations, leading to garbage collection stutters.
**Action:** Always use scalar multiplication (`scale = maxRadius / currentDistance`) for vector clamping in game loops, and hoist immutable drawing objects out of the Canvas draw phase using `remember`.
