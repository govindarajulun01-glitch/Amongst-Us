## 2024-05-24 - Hoist Compose Drawing Objects
**Learning:** Instantiating immutable drawing objects like `Stroke` and `Color.copy()` inside Jetpack Compose `Canvas` `onDraw` phase causes frequent heap allocations during the 60fps game loop. This leads to frequent garbage collection and visible game stutter.
**Action:** Always hoist immutable drawing objects (Color, Stroke, etc.) out of the Canvas draw phase or cache them across frames.
