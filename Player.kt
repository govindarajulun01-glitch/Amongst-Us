enum class Role {
    CREWMATE,
    IMPOSTOR,
    UNASSIGNED,
}

enum class PlayerStatus {
    ALIVE,
    DEAD,
    GHOST,
}

enum class GameState {
    LOBBY,
    ROLE_REVEAL,
    PLAYING,
    EMERGENCY_MEETING,
    VOTING,
    GAME_OVER_CREWMATES_WIN,
    GAME_OVER_IMPOSTORS_WIN,
}

data class Position(
    val x: Float,
    val y: Float,
)

data class Player(
    val id: String,
    val name: String,
    val role: Role = Role.UNASSIGNED,
    val status: PlayerStatus = PlayerStatus.ALIVE,
    val position: Position = Position(0f, 0f),
    val colorHex: String = "#FF0000",
    val isReady: Boolean = false,
)
