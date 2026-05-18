## 2024-05-18 - Compose Canvas Heap Churn Optimization
**Learning:** In a 60fps manually driven Jetpack Compose `Canvas` loop (often used in this codebase for 2D maps and joysticks), creating immutable drawing objects like `Color` and `Stroke` inside the `draw` scope causes frequent heap allocations leading to garbage collection stuttering.
**Action:** Always hoist immutable drawing configuration objects (colors, strokes, brushes) to top-level or `remember`ed properties outside of the continuous `Canvas` draw phase.
