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
) {
    init {
        require(id.isNotBlank()) { "id cannot be blank" }
        require(id.length <= 100) { "id is too long (max 100 characters)" }
        require(name.isNotBlank()) { "name cannot be blank" }
        require(name.length <= 50) { "name is too long (max 50 characters)" }
        require(COLOR_HEX_REGEX.matches(colorHex)) { "colorHex must be a valid hex color code" }
    }

    companion object {
        private val COLOR_HEX_REGEX = Regex("^#[0-9A-Fa-f]{6}([0-9A-Fa-f]{2})?$")
    }
}
