## 2026-05-27 - Jetpack Compose Canvas Memory Optimizations
**Learning:** Instantiating immutable drawing objects (like `Color.copy()`, `Stroke()`) inside the Compose `Canvas` draw phase causes continuous heap allocation because the draw phase executes on every frame in a 60fps game loop. This leads to frequent garbage collection and rendering stutter.
**Action:** Always hoist immutable drawing objects (like Color and Stroke) out of the Canvas draw phase to top-level `val` constants or use `remember` if they depend on state.
