import munit.FunSuite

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

class AdditionalZoneTest extends FunSuite {
  //we create weather and unit cards
  val bitingFrost = new WeatherCard(
    name = "Biting Frost",
    specialAbility = "Reduce all Melee unit strengths to 1"
  )

  val impenetrableFog = new WeatherCard(
    name = "Impenetrable Fog",
    specialAbility = "Reduce all Ranged unit strengths to 1"
  )

  val archer = new UnitCard(
    name = "Blue Stripes Archer",
    classification = "Distance",
    strength = 6,
    specialAbility = "",
    cardType = "Unit"
  )


  //we create zones
  var melee=new MeleeZone(List())
  var distance=new DistanceZone(List())
  var siege=new SiegeZone(List())

  var cards = List[Card]()
  var anAdditionalZone = new AdditionalZone(List(),siege,distance,melee)

  /**
   * test case: verifies that only weathercard instances can be added to the additionalzone.
   * attempting to add a unitcard should return an error message and not increase the card count.
   * successfully adding a weathercard should return a success message and increase the card count.
   */
  test("we can only add a card type wheater") {
    assertEquals(anAdditionalZone.add(archer),"we cant add unit cards here")
    assertEquals(anAdditionalZone.cards.size, 0)
    assertEquals(anAdditionalZone.add(impenetrableFog), "new weather applied")
    assertEquals(anAdditionalZone.cards.size, 1)
  }

  /**
   * test case: verifies that the additionalzone cannot contain more than one card.
   * after adding one weathercard, attempting to add another should return an error message.
   * the card count should remain at 1.
   */
  test("we cant add two cards in this zone") {
    anAdditionalZone.add(impenetrableFog)
    assertEquals(anAdditionalZone.add(bitingFrost),"there is already a weather type card")
  }
}