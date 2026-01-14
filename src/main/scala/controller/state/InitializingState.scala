package controller.state

import controller.GameController
import model.board._
import model.player.Player
import model.card.{UnitCard, WeatherCard, Card}
import scala.util.Random

/**
 * InitializingState is the first state of the game.
 * It sets up the players, their decks, the board, and prepares
 * everything needed before the first round begins.
 *
 * After initialization, it immediately transitions to PlayerTurnState.
 */
class InitializingState(controller: GameController) extends GameState {

  override def onEnter(): Unit = {

    /**
     * Creates a randomized deck with unit cards and one weather card.
     * Used to give each player a starting deck.
     */
    def createDeck(): List[Card] = {
      val meleeCards =
        (1 to 10).map(i =>
          new UnitCard(s"Melee-$i", "melee", 5 + i % 3, "", "Unit")
        )

      val distanceCards =
        (1 to 10).map(i =>
          new UnitCard(s"Dist-$i", "distance", 4 + i % 4, "", "Unit")
        )

      val siegeCards =
        (1 to 4).map(i =>
          new UnitCard(s"Siege-$i", "siege", 6 + i % 2, "", "Unit")
        )

      val weatherCard =
        List(new WeatherCard("Clear", "Weather", "Weather", "clear weather"))

      Random.shuffle(
        (meleeCards ++ distanceCards ++ siegeCards ++ weatherCard).toList
      )
    }

    // Empty zones for each player
    val emptyMelee = new MeleeZone(List())
    val emptyDistance = new DistanceZone(List())
    val emptySiege = new SiegeZone(List())

    // Shared weather zone
    val weather = new AdditionalZone(List(), emptySiege, emptyDistance, emptyMelee)

    // Create both players with default values
    controller.player1 = new Player(
      "Human", emptySiege, emptyDistance, emptyMelee, 2, createDeck(), List()
    )

    controller.player2 = new Player(
      "CPU", emptySiege, emptyDistance, emptyMelee, 2, createDeck(), List()
    )

    // Initialize board using both players and weather zone
    controller.board = new Board(controller.player1, controller.player2, weather)

    // Move to the next game state
    controller.changeState(new PlayerTurnState(controller))
  }

  // No actions allowed in this state
  override def playCard(): Unit = {}
  override def passTurn(): Unit = {}
  override def next(): Unit = {}
}
