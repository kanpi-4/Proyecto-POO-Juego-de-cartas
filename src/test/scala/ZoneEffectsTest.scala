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

class ZoneEffectsTest extends FunSuite {

  // we create some cards
  val melee1 = new UnitCard("Soldier", "melee", 5, "", "Unit")
  val melee2 = new UnitCard("Soldier", "melee", 5, "", "Unit")
  val distance1 = new UnitCard("Archer", "distance", 4, "", "Unit")
  val siege1 = new UnitCard("Catapult", "siege", 6, "", "Unit")

  // we crate zones
  val meleeZone = new MeleeZone(List(melee1, melee2))
  val distanceZone = new DistanceZone(List(distance1))
  val siegeZone = new SiegeZone(List(siege1))

  /**
   * test case: verifies that the "moral reinforcement" ability increases the strength of all other cards in the zone by 1.
   * the ability card itself should not be affected.
   * applies the ability to a meleezone containing two cards with strength 5, expecting them to become 6.
   */
  test("Moral reinforcement increases all others' strength by 1") {
    val card = new UnitCard("Leader", "melee", 7, "moral reinforcement", "Unit")
    meleeZone.applyAbility(card, meleeZone.cards)
    assertEquals(melee1.strength, 6)
    assertEquals(melee2.strength, 6)
  }

  /**
   * test case: verifies that the "close bond" ability doubles the strength of all cards with the same name in the zone.
   * creates a zone with two cards named "twin" (strength 3) and applies a bond card with the same name.
   * expects both cards' strength to become 6.
   */
  test("Close bond doubles strength of cards with same name") {
    val cardA = new UnitCard("Twin", "melee", 3, "", "Unit")
    val cardB = new UnitCard("Twin", "melee", 3, "", "Unit")
    val zone = new MeleeZone(List(cardA, cardB))
    val bondCard = new UnitCard("Twin", "melee", 3, "close bond", "Unit")
    zone.applyAbility(bondCard, zone.cards)
    assertEquals(cardA.strength, 6)
    assertEquals(cardB.strength, 6)
  }

  /**
   * test case: verifies that the "biting frost" weather effect sets the strength of all melee cards to 1.
   * applies the effect to a combined list of cards from all zones.
   * only cards with classification "melee" should be affected.
   */
  test("Biting frost sets melee cards to 1 strength") {
    val frost = new WeatherCard("Biting Frost", "Weather", "Weather", "biting frost")
    val all = meleeZone.cards ++ distanceZone.cards ++ siegeZone.cards
    meleeZone.applyAbility(frost, all)
    for (c <- all if c.classification == "melee") {
      assertEquals(c.asInstanceOf[UnitCard].strength, 1)
    }
  }

  /**
   * test case: verifies that the "impenetrable fog" weather effect sets the strength of all distance cards to 1.
   * applies the effect to a combined list of cards from all zones.
   * only cards with classification "distance" should be affected.
   */
  test("Impenetrable fog sets distance cards to 1 strength") {
    val fog = new WeatherCard("Fog", "Weather", "Weather", "impenetrable fog")
    val all = meleeZone.cards ++ distanceZone.cards ++ siegeZone.cards
    distanceZone.applyAbility(fog, all)
    for (c <- all if c.classification == "distance") {
      assertEquals(c.asInstanceOf[UnitCard].strength, 1)
    }
  }

  /**
   * test case: verifies that the "pouring rain" weather effect sets the strength of all siege cards to 1.
   * applies the effect to a combined list of cards from all zones.
   * only cards with classification "siege" should be affected.
   */
  test("Pouring rain sets siege cards to 1 strength") {
    val rain = new WeatherCard("Rain", "Weather", "Weather", "pouring rain")
    val all = meleeZone.cards ++ distanceZone.cards ++ siegeZone.cards
    siegeZone.applyAbility(rain, all)
    for (c <- all if c.classification == "siege") {
      assertEquals(c.asInstanceOf[UnitCard].strength, 1)
    }
  }

  /**
   * test case: verifies that the "clear weather" effect restores the original strength of affected cards.
   * creates a card with reduced strength (1) and applies clear weather.
   * expects the card's strength to return to its originalstrength value.
   */
  test("Clear weather restores original strength") {
    val cloudy = new WeatherCard("Sun", "Weather", "Weather", "clear weather")
    val weakCard = new UnitCard("Weakened", "melee", 1, "", "Unit")
    weakCard.strength = 1
    val zone = new MeleeZone(List(weakCard))
    zone.applyAbility(cloudy, zone.cards)
    assertEquals(weakCard.strength, weakCard.originalStrength)
  }
}