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


class UnitCardTest extends FunSuite {

  /**
   * test case: verifies that a unitcard correctly stores and returns all its constructor attributes.
   * checks the name, classification, strength, specialability, and cardtype fields.
   */
  test("UnitCard stores its attributes correctly") {
    val card = new UnitCard("Warrior", "melee", 5, "special ability", "unit")

    // Check that all attributes are stored correctly
    assertEquals(card.name, "Warrior")
    assertEquals(card.classification, "melee")
    assertEquals(card.strength, 5)
    assertEquals(card.specialAbility, "special ability")
    assertEquals(card.cardType, "unit")
  }

  /**
   * test case: verifies the hasspecialability method of unitcard.
   * a card with a non-empty specialability string should return true.
   * a card with an empty specialability string should return false.
   */
  test("UnitCard detects if it has a special ability") {
    val withAbility = new UnitCard("Mage", "siege", 4, "spell", "unit")
    val withoutAbility = new UnitCard("Soldier", "melee", 2, "", "unit")

    // Card with an ability should return true
    assert(withAbility.hasSpecialAbility)

    // Card without an ability should return false
    assert(!withoutAbility.hasSpecialAbility)
  }
}