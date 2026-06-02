## $(date +%Y-%m-%d) - Hoist immutable drawing objects
**Learning:** In Jetpack Compose, allocating immutable drawing objects (like Color and Stroke) inside the Canvas draw phase causes frequent heap allocations and garbage collection stutter.
**Action:** Always hoist immutable drawing objects out of the Canvas draw phase to top-level properties or remember blocks.
