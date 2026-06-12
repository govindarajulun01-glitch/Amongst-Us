## 2026-06-12 - Hoisting Compose Canvas Drawing Objects
**Learning:** In Jetpack Compose, declaring complex objects (like Color.copy() or Stroke()) inside the Canvas draw block causes them to be reallocated on every frame (e.g., 60 times a second during dragging or animations). This leads to frequent garbage collection and UI stutter.
**Action:** Always hoist immutable drawing objects out of the Canvas block (e.g., to file-level private vals or remember them) to prevent unnecessary allocations.
