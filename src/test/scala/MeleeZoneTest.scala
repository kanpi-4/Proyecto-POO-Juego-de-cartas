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
class MeleeZoneTest extends FunSuite{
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
    specialAbility = "Bond", // aumenta fuerza si hay más iguales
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
    specialAbility = "Medic", // puede revivir otra carta del cementerio
    cardType = "Unit"
  )

  val catapult = new UnitCard(
    name = "Redanian Catapult",
    classification = "siege",
    strength = 8,
    specialAbility = "",
    cardType = "Unit"
  )
  var cards=List(shieldmaiden)
  var MeleeArea1=new MeleeZone(cards)


  /**
   * test case: verifies that a meleezone only accepts unitcards with classification "melee".
   * attempting to add a unitcard with classification "siege" should return an error message and not increase the card count.
   * successfully adding a "melee" classification unitcard should return a success message and increase the card count.
   * the test adds two valid melee cards to an already initialized zone with one card, expecting the final count to be 3.
   */
  test("we cant put another types of cards, only melee cards"){

    assertEquals(MeleeArea1.add(catapult),"we cant add this card here")
    assertEquals(MeleeArea1.add(shieldmaiden),"new card added to melee area")
    assertEquals(MeleeArea1.cards.size,2)
    assertEquals(MeleeArea1.add(swordsman),"new card added to melee area")
    assertEquals(MeleeArea1.cards.size,3)

  }



}