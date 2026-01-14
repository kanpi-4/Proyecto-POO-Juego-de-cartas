package model.card

import model.board.Board
import model.board.AdditionalZone
import model.board.DistanceZone
import model.board.MeleeZone
import model.board.SiegeZone
import model.board.Zone

import model.player.Player

/** base interface for all card types in the game.
 * cards have a name, a classification (melee, distance, siege, weather, etc.),
 * and may include a special ability.
 */
trait Card {

  /** name of the card (used for close-bond effects, logging, etc.) */
  def name: String

  /** type/category of the card (melee, distance, siege, weather...). */
  def classification: String

  /** special ability keyword that defines additional behavior. */
  def specialAbility: String

  /** double-dispatch entry point.
   * A card calls the corresponding method on the given zone (e.g. addUnitCard, addWeatherCard).
   */
  def addTo(zone: Zone): String

  /** optional effect applied by this card to a list of cards.
   * Most cards leave this empty, but weather and ability cards override it.
   */
  def applyEffect(cards: List[Card]): Unit = {}
}

