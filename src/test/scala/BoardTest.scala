import model.board.Board
import model.board.AdditionalZone
import model.board.DistanceZone
import model.board.MeleeZone
import model.board.SiegeZone
import model.board.Zone

import model.player.Player

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard

import munit.FunSuite

class BoardTest extends FunSuite {

  // we create zones for players
  val siegeZone1 = new SiegeZone(List())
  val distanceZone1 = new DistanceZone(List())
  val meleeZone1 = new MeleeZone(List())

  val siegeZone2 = new SiegeZone(List())
  val distanceZone2 = new DistanceZone(List())
  val meleeZone2 = new MeleeZone(List())

  // some test cards
  val unitCard1 = new UnitCard("Guerrero", "melee", 5, "", "Unit")
  val unitCard2 = new UnitCard("Arquero", "distance", 4, "Disparo Preciso", "Unit")
  val weatherCard = new WeatherCard("Escarcha Mordiente")

  // we create desks and hands
  val deck1 = List(unitCard1, unitCard2)
  val hand1 = List(unitCard1)
  val deck2 = List(weatherCard)
  val hand2 = List(unitCard2)

  // we create player tests
  val player1 = new Player(
    name = "Jugador 1",
    siegeZone = siegeZone1,
    distanceZone = distanceZone1,
    meleeZone = meleeZone1,
    gems = 2,
    initialDeck = deck1,
    initialHand = hand1
  )

  val player2 = new Player(
    name = "Jugador 2",
    siegeZone = siegeZone2,
    distanceZone = distanceZone2,
    meleeZone = meleeZone2,
    gems = 2,
    initialDeck = deck2,
    initialHand = hand2
  )

  //we create zones
  var melee = new MeleeZone(List())
  var distance = new DistanceZone(List())
  var siege = new SiegeZone(List())

  val weatherZone = new AdditionalZone(List(weatherCard),siege,distance,melee)

  //finally we create a board
  val board = new Board(player1, player2, weatherZone)

  /**
   * test case: verifies that the board correctly stores its main components.
   * checks that the board's player1, player2, and weatherzone attributes match
   * the objects passed during construction.
   */
  test("a board have corrects attributes") {
    assertEquals(board.player1, player1)
    assertEquals(board.player2, player2)
    assertEquals(board.weatherZone, weatherZone)
  }

  /**
   * test case: verifies that the players within the board have the expected initial state.
   * checks player names, gem counts, and initial hand sizes.
   * note: this test primarily validates the player objects themselves, not directly the board.
   */
  test("players have correct initial state") {
    assertEquals(player1.name, "Jugador 1")
    assertEquals(player2.name, "Jugador 2")
    assertEquals(player1.gems, 2)
    assertEquals(player2.gems, 2)
    assertEquals(player1.initialHand.size, 1)
    assertEquals(player2.initialHand.size, 1)
  }
}