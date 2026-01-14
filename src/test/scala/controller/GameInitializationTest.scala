import munit.FunSuite
import controller.GameController
import controller.state._

/**
 * Tests related to the correct initialization of the game.
 * Ensures that the controller starts in the proper state
 * and that startGame() performs the expected transitions.
 */
class GameInitializationTest extends FunSuite {

  /**
   * When a new GameController is created,
   * it should begin in the InitializingState.
   */
  test("Game should start in InitializingState") {
    val game = new GameController()
    assert(game.currentState.isInstanceOf[InitializingState])
  }

  /**
   * After calling startGame(), the controller should transition
   * into a playable state — either RoundStartState or PlayerTurnState.
   * (Exact state depends on internal setup logic.)
   */
  test("Calling startGame should transition to PlayerTurnState or RoundStartState") {
    val game = new GameController()
    game.startGame()

    assert(
      game.currentState.isInstanceOf[PlayerTurnState] ||
        game.currentState.isInstanceOf[RoundStartState]
    )
  }
}
