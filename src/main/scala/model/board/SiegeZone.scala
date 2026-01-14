package model.board

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard
import model.player.Player

/**
 * zone representing the siege combat row.
 *
 * only unit cards with classification "siege" can be placed here.
 * weather cards cannot be added to this zone.
 *
 * follows the same logic as DistanceZone and MeleeZone, using
 * double dispatch so each card type defines how it interacts
 * with the zone.
 *
 * @param cards list of siege unit cards currently placed in this zone
 */
class SiegeZone(var cards: List[UnitCard]) extends Zone {

  /** name used to identify this board zone. */
  override def classification: String = "Siege Zone"

  /**
   * adds a siege unit card to the zone if it matches the correct classification.
   *
   * @return status message for UI/tests.
   */
  override def addUnitCard(card: UnitCard): String = {
    if (card.classification != "siege") {
      "we cant add this card here"
    } else {
      applyAbility(card, cards)
      cards = cards :+ card
      "new card added to siege area"
    }
  }

  /**
   * Weather cards are not allowed in this zone.
   */
  override def addWeatherCard(card: WeatherCard): String = {
    "we cant add weather cards here"
  }
}
