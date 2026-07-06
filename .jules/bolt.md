## 2026-07-06 - Optimize Vector Clamping in Joystick
**Learning:** Clamping vector lengths in high-frequency loops (like drag gestures) using trigonometric functions (`atan2`, `cos`, `sin`) is computationally expensive.
**Action:** Use scalar multiplication (`scale = maxRadius / currentDistance`) instead to improve performance and reduce overhead during continuous events.
