## 2026-06-30 - Optimize Vector Clamping
**Learning:** In high-frequency loops (like game loops or UI drag gestures), using expensive trigonometric functions (`atan2`, `cos`, `sin`) can cause computational overhead.
**Action:** When clamping vector lengths, use scalar multiplication (`scale = maxRadius / currentDistance`) instead of calculating angles, to improve computational performance.
