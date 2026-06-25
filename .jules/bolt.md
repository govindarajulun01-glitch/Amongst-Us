## 2026-06-25 - Virtual Joystick Optimizations
**Learning:** High-frequency drag gestures shouldn't use trig functions (`atan2`, `cos`, `sin`) for vector clamping, and immutable drawing objects like `Stroke` should be hoisted out of Compose `Canvas` draw blocks to avoid GC stutter. `Color` should be a local variable instead of `remember`ed to avoid boxing.
**Action:** Always prefer scalar multiplication (`radius / distance`) for vector clamping and hoist `Stroke` objects with `remember` in Jetpack Compose UI loops.
