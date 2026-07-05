
## 2026-07-05 - Optimize VirtualJoystick high-frequency loop and Canvas rendering
**Learning:** Clamping vector lengths in high-frequency loops (like game loops or UI drag gestures) using expensive trigonometric functions (`atan2`, `cos`, `sin`) creates a computational bottleneck. Additionally, allocating objects like `Stroke` inside a `Canvas` drawing block causes frequent heap allocations and GC stutter during 60fps rendering.
**Action:** Avoid trigonometric functions for vector scaling; use scalar multiplication instead (`scale = maxRadius / currentDistance`). Hoist immutable drawing objects out of the `Canvas` draw phase (e.g., using `remember`) to avoid reallocations on every frame.
