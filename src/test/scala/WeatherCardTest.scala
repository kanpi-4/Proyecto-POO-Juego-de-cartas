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


class WeatherCardTest extends FunSuite {

  /**
   * test case: verifies that a weathercard correctly stores its name,
   * allows updating its special ability, and always has the cardtype "weather".
   * uses the addeffect method to set the special ability.
   */
  test("WeatherCard should store and update its attributes correctly") {
    val card = new WeatherCard("Snow Card")
    card.addEffect("freezes units")

    // Verify that the card name is stored correctly
    assertEquals(card.name, "Snow Card")

    // Verify that the effect can be updated
    assertEquals(card.specialAbility, "freezes units")

    // Verify that the card type is always "Weather"
    assertEquals(card.cardType, "Weather")
  }
}