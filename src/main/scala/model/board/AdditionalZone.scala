package model.board

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard
import model.player.Player

/**
 * additionalZone represents the area of the board where weather cards are played.
 * only weather cards are allowed here; unit cards cannot be placed.
 *
 * When a new weather card is added:
 *   - Any previous weather effect is cleared (unit strengths reset).
 *   - The new weather effect is applied to all units on the board.
 *
 * this class uses double dispatch through addUnitCard/addWeatherCard, 
 * allowing each card type to determine how it interacts with this zone.
 *
 * @param cards        weather cards currently active in this zone (usually 0 or 1)
 * @param siegeZone    reference to the siege zone for applying/resetting effects
 * @param distanceZone reference to the distance zone for applying/resetting effects
 * @param meleeZone    reference to the melee zone for applying/resetting effects
 */
class AdditionalZone(
                      var cards: List[WeatherCard],
                      siegeZone: SiegeZone,
                      distanceZone: DistanceZone,
                      meleeZone: MeleeZone
                    ) extends Zone {

  /** human-readable name for this zone. */
  override def classification: String = "Additional Zone"

  /**
   * unit cards cannot be placed in this zone.
   * method exists only to support double dispatch.
   */
  override def addUnitCard(card: UnitCard): String = {
    "we cant add unit cards here"
  }

  /**
   * adds a new weather card, replacing any existing one.
   * Old weather effects are removed and the new one is applied.
   *
   * @return Status message for UI/tests.
   */
  override def addWeatherCard(card: WeatherCard): String = {

    // if there is an weather card already, then we cant add another one
    if (cards.nonEmpty) {
      return "there is already a weather type card"
    }

    val allCards = siegeZone.cards ++ meleeZone.cards ++ distanceZone.cards

    // apply new weather
    applyAbility(card, allCards)

    cards = List(card)
    "new weather applied"
  }

}
