package model.board

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard
import model.player.Player

/**
 * zone representing the distance (ranged) combat area.
 *
 * only unit cards classified as "distance" can be placed here.
 * weather cards cannot be added to this zone.
 *
 * the add methods use double dispatch to ensure that each card type
 * decides how it interacts with the zone.
 *
 * @param cards list of distance unit cards currently in the zone
 */
class DistanceZone(var cards: List[UnitCard]) extends Zone {

  /** name used to identify this zone. */
  override def classification: String = "Distance Zone"

  /**
   * attempts to add a unit card to the distance zone.
   * only cards with classification == "distance" are accepted.
   *
   * @return a status message used by UI or tests.
   */
  override def addUnitCard(card: UnitCard): String = {
    if (card.classification != "distance") {
      "we cant add this card here"
    } else {
      // Apply any special abilities before placing the card
      applyAbility(card, cards)
      cards = cards :+ card
      "new card added to distance area"
    }
  }

  /**
   * Weather cards cannot be placed in the distance zone.
   */
  override def addWeatherCard(card: WeatherCard): String = {
    "we cant add weather cards here"
  }
}
