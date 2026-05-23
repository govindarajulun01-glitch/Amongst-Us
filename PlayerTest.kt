import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PlayerTest {
    @Test
    fun `player with only id and name gets correct default values`() {
        val player = Player(id = "1", name = "TestPlayer")

        assertEquals("1", player.id)
        assertEquals("TestPlayer", player.name)
        assertEquals(Role.UNASSIGNED, player.role)
        assertEquals(PlayerStatus.ALIVE, player.status)
        assertEquals(0f, player.position.x)
        assertEquals(0f, player.position.y)
        assertEquals("#FF0000", player.colorHex)
        assertFalse(player.isReady)
    }

    @Test
    fun `player with custom values initializes correctly`() {
        val player =
            Player(
                id = "2",
                name = "Impostor",
                role = Role.IMPOSTOR,
                status = PlayerStatus.GHOST,
                position = Position(10f, 20f),
                colorHex = "#00FF00",
                isReady = true,
            )

        assertEquals("2", player.id)
        assertEquals("Impostor", player.name)
        assertEquals(Role.IMPOSTOR, player.role)
        assertEquals(PlayerStatus.GHOST, player.status)
        assertEquals(10f, player.position.x)
        assertEquals(20f, player.position.y)
        assertEquals("#00FF00", player.colorHex)
        assertTrue(player.isReady)
    }

    @Test
    fun `player status enum has expected values`() {
        val statuses = PlayerStatus.values()
        assertEquals(3, statuses.size)
        assertTrue(statuses.contains(PlayerStatus.ALIVE))
        assertTrue(statuses.contains(PlayerStatus.DEAD))
        assertTrue(statuses.contains(PlayerStatus.GHOST))
    }

    @Test
    fun `role enum has expected values`() {
        val roles = Role.values()
        assertEquals(3, roles.size)
        assertTrue(roles.contains(Role.CREWMATE))
        assertTrue(roles.contains(Role.IMPOSTOR))
        assertTrue(roles.contains(Role.UNASSIGNED))
    }

    @Test
    fun `game state enum has expected values`() {
        val states = GameState.values()
        assertEquals(7, states.size)
        assertTrue(states.contains(GameState.LOBBY))
        assertTrue(states.contains(GameState.ROLE_REVEAL))
        assertTrue(states.contains(GameState.PLAYING))
        assertTrue(states.contains(GameState.EMERGENCY_MEETING))
        assertTrue(states.contains(GameState.VOTING))
        assertTrue(states.contains(GameState.GAME_OVER_CREWMATES_WIN))
        assertTrue(states.contains(GameState.GAME_OVER_IMPOSTORS_WIN))
    }
}
