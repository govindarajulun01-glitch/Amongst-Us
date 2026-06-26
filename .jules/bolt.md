## 2026-06-26 - Optimize vector clamping
**Learning:** When clamping vector lengths in high-frequency loops (like game loops or UI drag gestures), avoid expensive trigonometric functions (`atan2`, `cos`, `sin`).
**Action:** Instead, use scalar multiplication (`scale = maxRadius / currentDistance`) to improve computational performance.
