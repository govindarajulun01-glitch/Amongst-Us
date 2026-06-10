## 2026-06-10 - Hoist Compose Canvas Drawing Objects
**Learning:** Immutable drawing objects like Color and Stroke instantiated inside a Jetpack Compose Canvas draw phase cause frequent heap allocations. Since Canvas redraws continuously during dragging, this triggers garbage collection stutter.
**Action:** Always hoist immutable drawing objects out of the Canvas block to top-level constants or wrapped in remember {} to avoid reallocations.
