## 2026-07-04 - Optimize drag vector clamping using scalar math
**Learning:** When clamping vector lengths in high-frequency loops (like game loops or UI drag gestures), avoid expensive trigonometric functions (`atan2`, `cos`, `sin`).
**Action:** Use scalar multiplication (`scale = maxRadius / currentDistance`) to improve computational performance instead.
