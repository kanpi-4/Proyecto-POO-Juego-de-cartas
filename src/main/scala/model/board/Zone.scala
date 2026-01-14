package model.board

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard

import model.player.Player

/** base interface for every type of board zone.
 *  zone receives cards and decides how to handle them using double dispatch.
 */
trait Zone {

  /** Name of this zone (melee, distance, siege, additional, etc.) */
  def classification: String

  /** Handles adding a UnitCard into this zone (second dispatch). */
  def addUnitCard(card: UnitCard): String

  /** Handles adding a WeatherCard into this zone (second dispatch). */
  def addWeatherCard(card: WeatherCard): String

  /** First dispatch: the card decides how to be added into this zone.
   * This triggers the correct addXCard(...) method.
   */
  def add(card: Card): String = {
    card.addTo(this)
  }

  /** Applies any special ability from the card to the list of cards in this zone.
   * Weather cards, buffs, bond effects, etc. are handled by the card itself.
   */
  def applyAbility(card: Card, cards: List[Card]): Unit = {
    card.applyEffect(cards)
  }
}
