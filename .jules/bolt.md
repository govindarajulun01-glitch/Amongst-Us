## 2026-07-08 - Optimize Vector Clamping
**Learning:** In high-frequency game loops like drag gestures, calculating trigonometric functions (atan2, cos, sin) to clamp vector magnitudes introduces unnecessary overhead.
**Action:** Always prefer scalar multiplication (`scale = maxRadius / currentDistance`) to constrain vectors to a maximum radius for improved performance.
