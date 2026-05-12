## 2026-05-12 - Jetpack Compose Canvas Draw Phase Optimization
**Learning:** Instantiating immutable drawing objects (like `Color` and `Stroke`) inside the Canvas draw phase causes frequent heap allocations. In a 60fps game loop, this leads to rapid garbage collection and observable stutter.
**Action:** Always hoist immutable drawing objects outside of the Canvas draw phase (typically to the top level or a companion object) to prevent unnecessary allocations.

## 2026-05-12 - Jetpack Compose PointerInput Deduplication
**Learning:** Duplicating logic across multiple `pointerInput` callbacks (like `onDragEnd` and `onDragCancel`) increases maintenance overhead and risk of inconsistencies.
**Action:** Extract identical logic across multiple pointer callbacks into a shared lambda within the local scope to reduce duplication.