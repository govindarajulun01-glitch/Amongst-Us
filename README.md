# 2D Multiplayer Social Deduction Game (Android)

## Architecture Overview
This project is an Android game built using Kotlin and Jetpack Compose.

### 1. Game Engine / UI Framework
**Jetpack Compose Canvas & Kotlin Coroutines (Game Loop)**
- **Why?** For a top-down 2D game without complex physics requirements, Jetpack Compose's native `Canvas` API is highly performant.
- A manual game loop is implemented using `withFrameNanos` or `LaunchedEffect` in Coroutines to handle state updates and redraws at 60fps.
- Compose seamlessly handles overlay menus (HUD, Voting, Sabotage), while `Canvas` renders the 2D map, shadows, and players.

### 2. State Management & Core Models
- `Player`: The primary entity, containing `Role`, `PlayerStatus`, `Position`, etc.
- `Role`: CREWMATE, IMPOSTOR, UNASSIGNED.
- `PlayerStatus`: ALIVE, DEAD, GHOST.
- `GameState`: Manages phases like LOBBY, PLAYING, VOTING, etc.

### 3. Multiplayer & Synchronization
**Ktor with WebSockets**
- **Why?** Real-time synchronization requires tight coordination (30-50ms latency). Ktor WebSockets provide a persistent, low-latency, duplex pipeline perfectly suited for movement synchronization, outperforming typical HTTP or Firebase Realtime Database response times under load.
