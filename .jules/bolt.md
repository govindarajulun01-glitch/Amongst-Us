## 2024-06-25 - Jetpack Compose Canvas Object Allocation
**Learning:** Jetpack Compose `Canvas` updates very frequently (60fps), meaning any object instantiated inside the `draw` phase—such as `Color` modifications (like `.copy(alpha = ...)`) or `Stroke` objects—causes continuous heap allocations. This leads to frequent Garbage Collection (GC) pauses resulting in UI stutter.
**Action:** Always hoist immutable drawing objects (like `Color`, `Stroke`, `Path`) outside of the `@Composable` or out of the `Canvas` draw loop into `remember` or top-level properties.
