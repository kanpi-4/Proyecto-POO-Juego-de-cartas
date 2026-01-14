import munit.FunSuite
import controller.GameController
import controller.state._

/**
 * Tests for PlayerTurnState behavior.
 *
 * Ensures that player actions (playCard / passTurn) performed while
 * the controller is in the player's turn cause a transition to the
 * computer's turn (ComputerTurnState).
 */
class PlayerTurnStateTest extends FunSuite {

  /**
   * When the human player invokes playCard() while in PlayerTurnState,
   * the controller must change to ComputerTurnState.
   */
  test("calling playCard in PlayerTurnState moves to ComputerTurnState") {
    val game = new GameController()
    game.startGame()

    game.playCard()

    assert(game.currentState.isInstanceOf[ComputerTurnState])
  }

  /**
   * When the human player invokes passTurn() while in PlayerTurnState,
   * the controller must change to ComputerTurnState.
   */
  test("calling passTurn moves to ComputerTurnState") {
    val game = new GameController()
    game.startGame()

    game.passTurn()

    assert(game.currentState.isInstanceOf[ComputerTurnState])
  }
}
