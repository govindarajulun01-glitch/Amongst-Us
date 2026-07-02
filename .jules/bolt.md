## 2026-07-02 - Optimize VirtualJoystick high-frequency draw and gesture loops
**Learning:** When clamping vector lengths in high-frequency loops (like game loops or UI drag gestures), avoid expensive trigonometric functions (`atan2`, `cos`, `sin`). Also, hoist immutable drawing objects out of the draw phase to avoid frequent heap allocations and GC stutter.
**Action:** Use scalar multiplication (`scale = maxRadius / currentDistance`) to improve computational performance, and wrap drawing objects in `remember { }` to prevent reallocation on every draw cycle.
