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
class DistanceZoneTest extends FunSuite {
  //we create some cards
  val swordsman = new UnitCard(
    name = "Temerian Swordsman",
    classification = "melee",
    strength = 4,
    specialAbility = "",
    cardType = "Unit"
  )

  val shieldmaiden = new UnitCard(
    name = "Skellige Shieldmaiden",
    classification = "melee",
    strength = 5,
    specialAbility = "Bond", // specail ability
    cardType = "Unit"
  )

  val archer = new UnitCard(
    name = "Blue Stripes Archer",
    classification = "distance",
    strength = 6,
    specialAbility = "",
    cardType = "Unit"
  )

  val ballistaOperator = new UnitCard(
    name = "Ballista Operator",
    classification = "distance",
    strength = 3,
    specialAbility = "Medic",
    cardType = "Unit"
  )

  val catapult = new UnitCard(
    name = "Redanian Catapult",
    classification = "siege",
    strength = 8,
    specialAbility = "",
    cardType = "Unit"
  )

  var cards=List(ballistaOperator,archer)
  //we create a distence zone
  var DistanceArea1 = new DistanceZone(cards)

  /**
   * test case: verifies that a distancezone only accepts unitcards with classification "distance".
   * attempting to add a unitcard with classification "melee" should return an error message and not increase the card count.
   * successfully adding a "distance" classification unitcard should return a success message and increase the card count.
   * the test adds two valid distance cards to an already initialized zone with two cards, expecting the final count to be 4.
   */
  test("we cant put another types of cards, only distance cards") {

    assertEquals(DistanceArea1.add(swordsman), "we cant add this card here")
    assertEquals(DistanceArea1.add(ballistaOperator), "new card added to distance area")
    assertEquals(DistanceArea1.cards.size, 3)
    assertEquals(DistanceArea1.add(archer), "new card added to distance area")
    assertEquals(DistanceArea1.cards.size, 4)
  }

}