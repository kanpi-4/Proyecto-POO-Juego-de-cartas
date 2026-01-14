import munit.FunSuite
import controller.GameController
import controller.state._
import model.card.UnitCard
import model.player.Player
import model.board.MeleeZone
import model.board.DistanceZone
import model.board.SiegeZone


class RoundEndStateTest extends FunSuite {

  /**
   * helper method to create a player with empty zones
   * @param name the player's name
   * @param gems the initial number of gems the player has
   * @return a new player instance with empty melee, distance, and siege zones
   */
  private def emptyPlayer(name: String, gems: Int) = {
    val melee = new MeleeZone(List())
    val distance = new DistanceZone(List())
    val siege = new SiegeZone(List())
    new model.player.Player(name, siege, distance, melee, gems, List(), List())
  }

  /**
   * test case: when one player has higher total strength,
   * the player with lower total strength should lose one gem.
   * the stronger player keeps the same number of gems.
   */
  test("Player with lower total strength loses 1 gem") {
    val game = new GameController()

    // players con zonas válidas
    game.player1 = emptyPlayer("P1", 2)
    game.player2 = emptyPlayer("P2", 2)

    // we add strenght only to player 1
    val strong = new UnitCard("Warrior", "melee", 20, "", "Unit")
    game.player1.meleeZone.cards = List(strong)

    // we execute roundendstate
    game.changeState(new RoundEndState(game))

    // player 2 must loss one gem
    assertEquals(game.player2.gems, 1)
    assertEquals(game.player1.gems, 2)
  }

  /**
   * test case: when both players have equal total strength (a tie),
   * both players should lose one gem.
   */
  test("tie makes both players lose 1 gem") {
    val game = new GameController()

    game.player1 = emptyPlayer("P1", 2)
    game.player2 = emptyPlayer("P2", 2)

    val a = new UnitCard("A", "melee", 10, "", "Unit")
    val b = new UnitCard("B", "melee", 10, "", "Unit")

    game.player1.meleeZone.cards = List(a)
    game.player2.meleeZone.cards = List(b)

    game.changeState(new RoundEndState(game))

    assertEquals(game.player1.gems, 1)
    assertEquals(game.player2.gems, 1)
  }
}