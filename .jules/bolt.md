## $(date +%Y-%m-%d) - Jetpack Compose Canvas Allocation Avoidance
**Learning:** Instantiating objects like `Color.copy()` or `Stroke()` inside the `Canvas` draw phase causes rapid heap allocations and garbage collection stutter during the 60fps Compose game loop.
**Action:** Always hoist immutable drawing objects out of the `Canvas` and wrap them in `remember { ... }` to optimize rendering performance.
