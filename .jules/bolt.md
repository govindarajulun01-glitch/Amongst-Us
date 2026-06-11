## 2026-06-11 - Hoisting Immutable Drawing Objects in Compose
**Learning:** Instantiating objects like `Stroke` or creating new `Color` instances inside a `Canvas` draw phase causes heap allocations on every frame (up to 60+ FPS), leading to GC stutter.
**Action:** Always hoist immutable drawing properties (like Color, Stroke, Brush) out of the `Canvas` phase to a static/top-level context or wrap in `remember` if state-dependent.
