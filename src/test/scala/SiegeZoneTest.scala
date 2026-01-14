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
class SiegeZoneTest extends FunSuite {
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
    specialAbility = "Bond", // spcial ability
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
    specialAbility = "Medic", // special aibility
    cardType = "Unit"
  )

  val catapult = new UnitCard(
    name = "Redanian Catapult",
    classification = "siege",
    strength = 8,
    specialAbility = "moral reinforcement",
    cardType = "Unit"
  )

  val killer = new UnitCard(
    name = "the big killer",
    classification = "siege",
    strength = 8,
    specialAbility = "",
    cardType = "Unit"
  )
  var cards=List()

  var SiegeArea1 = new SiegeZone(cards)

  /**
   * test case: verifies that a siegezone only accepts unitcards with classification "siege".
   * attempting to add a unitcard with classification "distance" should return an error message and not increase the card count.
   * successfully adding a "siege" classification unitcard should return a success message and increase the card count.
   * the test adds two valid siege cards to an initially empty zone, expecting the final count to be 2.
   */
  test("we cant put another types of cards, only siege cards") {

    assertEquals(SiegeArea1.add(archer), "we cant add this card here")
    assertEquals(SiegeArea1.add(catapult), "new card added to siege area")
    assertEquals(SiegeArea1.cards.size, 1)
    assertEquals(SiegeArea1.add(killer), "new card added to siege area")
    assertEquals(SiegeArea1.cards.size, 2)
  }

  /**
   * test case: verifies that when a card with a special ability (like "moral reinforcement") is added to the siegezone,
   * the ability is applied to existing cards in the zone.
   * the test expects that after adding a catapult with "moral reinforcement" ability,
   * the strength of all cards in the zone (including previously added ones) is increased by 1.
   * note: the test seems to assume the ability affects all cards in the zone, including the newly added one.
   */
  test("if we put a card with an ability, this ability is applied"){
    //killer and catapult has strenght 8

    val catapult1 = new UnitCard(
      name = "Redanian Catapult",
      classification = "siege",
      strength = 8,
      specialAbility = "moral reinforcement",
      cardType = "Unit"
    )

    SiegeArea1.add(catapult1)
    //catapult has the ability to add +1 strength
    assertEquals(SiegeArea1.cards(0).strength,9)
    assertEquals(SiegeArea1.cards(1).strength,9)
    assertEquals(SiegeArea1.cards(2).strength,8)
  }

}