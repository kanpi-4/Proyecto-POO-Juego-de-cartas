package controller

import munit.FunSuite
import controller.events._
import model.board._
import model.card.UnitCard
import model.player.Player

/**
 * Tests focused on verifying that RoundEndState correctly
 * emits the expected notifications through the observer system.
 */
class GameNotificationTest extends FunSuite {

  /**
   * Creates a player with empty zones, empty hand/deck, and a chosen gem count.
   * Useful for isolating tests that only depend on gem logic and notifications.
   */
  private def emptyPlayer(name: String, gems: Int): Player = {
    val melee = new MeleeZone(List())
    val distance = new DistanceZone(List())
    val siege = new SiegeZone(List())
    new Player(name, siege, distance, melee, gems, List(), List())
  }

  /**
   * Creates an empty weather zone with fresh combat zones.
   * Necessary because RoundEndState may interact with the board.
   */
  private def freshWeatherZone(): AdditionalZone = {
    val melee = new MeleeZone(List())
    val distance = new DistanceZone(List())
    val siege = new SiegeZone(List())
    new AdditionalZone(List(), siege, distance, melee)
  }

  /**
   * If a player's gems drop to zero after computing the round winner,
   * the game must emit:
   *   - GemsChanged(playerName, 0)
   *   - GameEnded
   */
  test("RoundEndState notifies GemsChanged and GameEnded when gems drop to zero") {
    val game = new GameController()

    // P2 starts with 1 gem so that losing the round will drop them to 0
    game.player1 = emptyPlayer("P1", 2)
    game.player2 = emptyPlayer("P2", 1)

    game.board = new Board(game.player1, game.player2, freshWeatherZone())

    val events = scala.collection.mutable.ListBuffer[GameNotification]()
    val observer = new controller.events.GameObserver {
      def onNotify(e: GameNotification): Unit = events.append(e)
    }
    game.addObserver(observer)

    // P1 wins: higher melee strength
    game.player1.meleeZone.cards = List(new UnitCard("A", "melee", 10, "", "Unit"))
    game.player2.meleeZone.cards = List()

    game.changeState(new controller.state.RoundEndState(game))

    // Expect gem reduction and final game notification
    assert(events.exists {
      case GemsChanged("P2", 0) => true
      case _ => false
    })

    assert(events.contains(GameEnded))
  }

  /**
   * If neither player's gems reach zero at the end of the round,
   * the state should notify only RoundEnded.
   */
  test("RoundEndState notifies RoundEnded when nobody reaches zero gems") {
    val game = new GameController()

    game.player1 = emptyPlayer("P1", 2)
    game.player2 = emptyPlayer("P2", 2)

    game.board = new Board(game.player1, game.player2, freshWeatherZone())

    val events = scala.collection.mutable.ListBuffer[GameNotification]()
    val observer = new controller.events.GameObserver {
      def onNotify(e: GameNotification): Unit = events.append(e)
    }
    game.addObserver(observer)

    // Both players tie → no gem changes → only RoundEnded
    game.player1.meleeZone.cards = List(new UnitCard("A", "melee", 5, "", "Unit"))
    game.player2.meleeZone.cards = List(new UnitCard("B", "melee", 5, "", "Unit"))

    game.changeState(new controller.state.RoundEndState(game))

    assert(events.contains(RoundEnded))
  }
}
