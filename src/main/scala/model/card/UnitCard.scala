package model.card

import model.board.Board
import model.board.AdditionalZone
import model.board.DistanceZone
import model.board.MeleeZone
import model.board.SiegeZone
import model.board.Zone

import model.player.Player

/** represents a unit-type card (melee, distance, or siege).
 * unit cards have strength values and may include a special ability.
 * they use double-dispatch to decide how they interact with different zones.
 */
class UnitCard(
                val name: String,
                val classification: String,
                var strength: Int,
                val specialAbility: String,
                val cardType: String
              ) extends Card {

  /** returns true if the card has any special keyword-based ability. */
  def hasSpecialAbility: Boolean = specialAbility != ""

  /** stores the original base strength to allow weather effects to reset values. */
  val originalStrength: Int = strength

  /** double-dispatch entry: delegates to the correct method on the given zone. */
  override def addTo(zone: Zone): String = zone.addUnitCard(this)

  /** applies special effects such as moral reinforcement or close bond.
   * tese effects modify the strength of cards on the same row.
   */
  override def applyEffect(cards: List[Card]): Unit = {
    if (specialAbility == "moral reinforcement") {
      cards.foreach {
        case u: UnitCard => u.strength += 1
        case _ => ()
      }
    }

    if (specialAbility == "close bond") {
      val same = cards.collect { case u: UnitCard if u.name == this.name => u }
      same.foreach(u => u.strength *= 2)
    }
  }

}
