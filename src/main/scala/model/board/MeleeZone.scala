package model.board

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard
import model.player.Player

/**
 * zone representing the melee combat row.
 *
 * only unit cards whose classification is "melee" can be placed here.
 * weather cards are not allowed in this zone.
 *
 * this class follows the same logic as DistanceZone and uses 
 * double dispatch to let each card type decide how it interacts
 * with the zone.
 *
 * @param cards list of melee unit cards currently placed in this zone
 */
class MeleeZone(var cards: List[UnitCard]) extends Zone {

  /** name used for identifying this zone. */
  override def classification: String = "Melee Zone"

  /**
   * attempts to add a melee unit card to the zone.
   * only cards classified as "melee" are accepted.
   *
   * @return status message for UI/tests.
   */
  override def addUnitCard(card: UnitCard): String = {
    if (card.classification != "melee") {
      "we cant add this card here"
    } else {
      applyAbility(card, cards)
      cards = cards :+ card
      "new card added to melee area"
    }
  }

  /**
   * Weather cards cannot be added to the melee zone.
   */
  override def addWeatherCard(card: WeatherCard): String = {
    "we cant add weather cards here"
  }
}
