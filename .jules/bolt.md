## 2024-03-24 - Canvas Recomposition Optimization
**Learning:** In Compose, immutable drawing objects like `Color`, `Stroke`, etc., shouldn't be recreated inside the `Canvas` `onDraw` phase, as it executes very frequently (60fps). `onDragEnd` and `onDragCancel` in `detectDragGestures` share logic, but moving it to a standard lambda variable allocates a new lambda object on every recomposition.
**Action:** Wrap the shared lambda in `remember` or inline the duplicated logic to avoid excessive garbage collection stutters.
## 2026-06-16 - Optimize Compose Canvas Allocations
**Learning:** Immutable drawing objects like Color and Stroke should be hoisted out of the Canvas draw phase to avoid frequent heap allocations and garbage collection stutter during 60fps rendering.
**Action:** Always declare these objects as constants outside of the onDraw block or @Composable function.
