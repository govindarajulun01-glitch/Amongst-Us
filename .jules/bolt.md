## 2024-05-14 - Jetpack Compose Canvas Allocation Stutter
**Learning:** Creating immutable drawing objects like `Stroke` or evaluating `Color.copy()` inside a Compose `Canvas` draw phase (which runs very frequently, potentially at 60fps) causes excessive heap allocations. In Android, this leads to frequent garbage collection (GC) cycles, which can cause micro-stutters and frame drops in the game loop.
**Action:** Always hoist immutable drawing objects (like `Color`, `Stroke`, `Brush`) out of the `Canvas` draw phase using `remember` or defining them at the composable/top level.
