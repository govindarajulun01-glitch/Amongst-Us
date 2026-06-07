## 2026-06-07 - Optimize Compose Canvas Drawing
**Learning:** In Jetpack Compose performance, always hoist immutable drawing objects (like Color and Stroke) out of the Canvas draw phase to avoid frequent heap allocations and garbage collection stutter.
**Action:** Declare immutable drawing objects as top-level properties or use `remember` outside of the `Canvas` lambda.
