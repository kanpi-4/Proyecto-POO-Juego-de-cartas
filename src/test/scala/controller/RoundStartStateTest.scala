import munit.FunSuite
import controller.GameController
import controller.state.RoundStartState
import model.player.Player
import model.board._
import model.card.UnitCard

class RoundStartStateTest extends FunSuite {

  /**
   * helper method to create a player with a deck of specified size.
   * the deck is filled with placeholder unitcards.
   * @param name the player's name
   * @param deckSize the number of cards to put in the deck
   * @return a player with an empty hand, empty zones, 2 gems, and the specified deck
   */
  private def playerWithDeck(name: String, deckSize: Int): Player = {
    val deck = List.fill(deckSize)(
      new UnitCard("Test", "melee", 1, "", "Unit")
    )

    new Player(
      name,
      new SiegeZone(List()),
      new DistanceZone(List()),
      new MeleeZone(List()),
      2,
      deck,
      List()
    )
  }

  /**
   * test case: verifies that in the first round (round 1),
   * each player draws 10 cards into their initialhand.
   * the player's deck should have enough cards (20 in this test) to allow the draw.
   */
  test("First round should draw 10 cards for each player") {
    val game = new GameController()

    game.player1 = playerWithDeck("P1", 20)
    game.player2 = playerWithDeck("P2", 20)
    game.board = new Board(game.player1, game.player2,
      new AdditionalZone(List(), null, null, null)
    )

    game.changeState(new RoundStartState(game))

    assertEquals(game.player1.initialHand.size, 10)
    assertEquals(game.player2.initialHand.size, 10)
  }

  /**
   * test case: verifies that in the second round (round 2),
   * each player draws 3 extra cards into their initialhand.
   * the currentround is set to 2 before changing to roundstartstate.
   */
  test("second round should draw 3 extra cards") {
    val game = new GameController()

    game.player1 = playerWithDeck("P1", 20)
    game.player2 = playerWithDeck("P2", 20)
    game.board = new Board(game.player1, game.player2,
      new AdditionalZone(List(), null, null, null)
    )

    game.currentRound = 2
    game.changeState(new RoundStartState(game))

    assertEquals(game.player1.initialHand.size, 3)
    assertEquals(game.player2.initialHand.size, 3)
  }
}