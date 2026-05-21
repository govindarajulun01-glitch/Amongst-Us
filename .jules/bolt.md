## 2024-05-18 - Hoist Immutable Drawing Objects Out of Jetpack Compose Canvas Phase
**Learning:** Instantiating immutable drawing objects (like `Color` and `Stroke`) directly inside the `Canvas` draw phase in Jetpack Compose leads to frequent heap allocations and garbage collection stutter during continuous re-renders (like in game loops or drag gestures).
**Action:** Always extract and hoist immutable drawing configuration objects as top-level properties or outside the `@Composable` scope to reuse the same instance, significantly improving rendering performance.
