import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals

class PlayerTest {
    @Test
    fun testDefaultPlayerValues() {
        val player = Player(id = "p1", name = "TestPlayer")

        assertEquals("p1", player.id)
        assertEquals("TestPlayer", player.name)
        assertEquals(Role.UNASSIGNED, player.role)
        assertEquals(PlayerStatus.ALIVE, player.status)
        assertEquals(Position(0f, 0f), player.position)
        assertEquals("#FF0000", player.colorHex)
        assertEquals(false, player.isReady)
    }

    @Test
    fun testCustomPlayerValues() {
        val position = Position(10.5f, 20.5f)
        val player =
            Player(
                id = "p2",
                name = "Impostor",
                role = Role.IMPOSTOR,
                status = PlayerStatus.DEAD,
                position = position,
                colorHex = "#0000FF",
                isReady = true,
            )

        assertEquals("p2", player.id)
        assertEquals("Impostor", player.name)
        assertEquals(Role.IMPOSTOR, player.role)
        assertEquals(PlayerStatus.DEAD, player.status)
        assertEquals(position, player.position)
        assertEquals("#0000FF", player.colorHex)
        assertEquals(true, player.isReady)
    }

    @Test
    fun testPositionEquality() {
        val pos1 = Position(1f, 2f)
        val pos2 = Position(1f, 2f)
        val pos3 = Position(2f, 1f)

        assertEquals(pos1, pos2)
        assertNotEquals(pos1, pos3)
    }

    @Test
    fun testDataClassCopy() {
        val player1 = Player("p1", "Test")
        val player2 = player1.copy(role = Role.CREWMATE, isReady = true)

        assertEquals("p1", player2.id)
        assertEquals("Test", player2.name)
        assertEquals(Role.CREWMATE, player2.role)
        assertEquals(PlayerStatus.ALIVE, player2.status)
        assertEquals(true, player2.isReady)
        assertNotEquals(player1, player2)
    }
}
