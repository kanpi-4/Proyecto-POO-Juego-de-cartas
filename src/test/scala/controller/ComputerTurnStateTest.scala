import munit.FunSuite
import controller.GameController
import controller.state._
import model.card.{UnitCard, WeatherCard}

/**
 * Tests for the ComputerTurnState.
 * Each test verifies a single decision the CPU should make
 * based on the game situation.
 */
class ComputerTurnStateTest extends FunSuite {

  /**
   * CPU should play a unit card if doing so
   * gives it a higher total strength than the opponent.
   */
  test("CPU plays a unit card when its total strength becomes greater") {
    val game = new GameController()
    game.startGame()

    // Strong unit so CPU prefers to play it
    val strong = new UnitCard("Soldier", "melee", 20, "", "Unit")
    game.player2.initialHand = List(strong)

    // Opponent has no melee cards → CPU wins by playing this
    game.player1.meleeZone.cards = List()

    game.changeState(new ComputerTurnState(game))

    game.next()

    // The card must be removed from the hand and added to melee zone
    assertEquals(game.player2.initialHand.size, 0)
    assert(game.player2.meleeZone.cards.contains(strong))
  }

  /**
   * CPU should use a weather card when it is losing the board
   * and the weather effect reduces opponent's strength.
   */
  test("CPU uses weather card when losing the board strength") {
    val game = new GameController()
    game.startGame()

    // Weather card that weakens melee cards
    val weather = new WeatherCard("Frost", "Weather", "Weather", "biting frost")
    game.player2.initialHand = List(weather)

    // Opponent has a very strong melee card → CPU is losing
    val strong = new UnitCard("Mega", "melee", 50, "", "Unit")
    game.player1.meleeZone.cards = List(strong)

    game.changeState(new ComputerTurnState(game))

    game.next()

    // The weather card must be played into the weather zone
    assertEquals(game.board.weatherZone.cards.size, 1)
  }
}
