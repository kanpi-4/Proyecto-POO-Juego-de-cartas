package model.card

import model.board.Board
import model.board.AdditionalZone
import model.board.DistanceZone
import model.board.MeleeZone
import model.board.SiegeZone
import model.board.Zone

import model.player.Player

/** represents a weather-type card.
 * weather cards apply global effects to an entire row when played.
 * they use double-dispatch to decide how they interact with different zones.
 */
class WeatherCard(
                   val name: String,
                   val classification: String = "Weather",
                   val cardType: String = "Weather",
                   var specialAbility: String = ""
                 ) extends Card {

  /** updates the weather effect that this card applies. */
  def addEffect(newEffect: String): Unit = {
    this.specialAbility = newEffect
  }

  /** double-dispatch entry: delegates the play action to the given zone. */
  override def addTo(zone: Zone): String = zone.addWeatherCard(this)

  /** applies the weather effect to a list of cards.
   * efects include:
   *  - biting frost → reduces all melee units to strength 1
   *  - impenetrable fog → reduces all distance units to strength 1
   *  - pouring rain → reduces all siege units to strength 1
   *  - clear weather → resets all units to their original strength
   */
  override def applyEffect(cards: List[Card]): Unit = {

    specialAbility match {

      case "biting frost" =>
        cards.collect { case u: UnitCard if u.classification == "melee" => u }
          .foreach(_.strength = 1)

      case "impenetrable fog" =>
        cards.collect { case u: UnitCard if u.classification == "distance" => u }
          .foreach(_.strength = 1)

      case "pouring rain" =>
        cards.collect { case u: UnitCard if u.classification == "siege" => u }
          .foreach(_.strength = 1)

      case "clear weather" =>
        cards.collect { case u: UnitCard => u }
          .foreach(u => u.strength = u.originalStrength)

      case _ => ()
    }
  }

}
