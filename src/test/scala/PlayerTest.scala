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

/** Test suite for Player */
class PlayerTest extends FunSuite {

  var player: Player = _

  val name = "Peter"
  // we made zones for a player
  val siegeZone = new SiegeZone(List())
  val distanceZone = new DistanceZone(List())
  val meleeZone = new MeleeZone(List())
  var gems = 5

  // 1. Warrior without ability
  val warrior = new UnitCard(
    name = "Northern Warrior",
    classification = "melee",
    strength = 6,
    specialAbility = "",
    cardType = "unit"
  )

  // 2. Archer with ability
  val archer = new UnitCard(
    name = "Elven Archer",
    classification = "distance",
    strength = 4,
    specialAbility = "Precise Shot",
    cardType = "unit"
  )

  // 3. Powerful mage
  val mage = new UnitCard(
    name = "Fire Mage",
    classification = "siege",
    strength = 8,
    specialAbility = "Fireball",
    cardType = "unit"
  )

  // 4. Frost weather card
  val frost = new WeatherCard(
    name = "Biting Frost",
    cardType = "weather"
  )

  // 5. Fog weather card
  val fog = new WeatherCard(
    name = "Impenetrable Fog",
    cardType = "weather"
  )

  var initialDeck = List(warrior, archer, fog)
  var initialHand = List(mage, frost)

  /**
   * runs before each test, creating a fresh player instance and verifying its initial state.
   * ensures that each test starts with a correctly constructed player.
   */
  override def beforeEach(context: BeforeEach): Unit = {
    player = new Player(name, siegeZone, distanceZone, meleeZone, gems, initialDeck, initialHand)
    assertEquals(player.name, name)
    assertEquals(player.siegeZone, siegeZone)
    assertEquals(player.distanceZone, distanceZone)
    assertEquals(player.meleeZone, meleeZone)
    assertEquals(player.gems, gems)
    assertEquals(player.initialDeck, initialDeck)
    assertEquals(player.initialHand, initialHand)
  }

  /**
   * test case: verifies that a player can draw a card from their deck.
   * the card is removed from the deck and added to the hand.
   * checks that hand size increases, deck size decreases, and the drawn card is the expected one.
   */
  test("A player can draw a card from the deck") {
    val handBefore = player.initialHand.size
    val deckBefore = player.initialDeck.size

    player.drawCard()

    assertEquals(player.initialHand.size, handBefore + 1)
    assertEquals(player.initialDeck.size, deckBefore - 1)
    assertEquals(player.initialHand.last, initialDeck.head)
  }

  /**
   * test case: verifies that drawing a card from an empty deck has no effect.
   * hand size and deck size remain unchanged.
   */
  test("Drawing a card when the deck is empty does nothing") {
    val playerWithEmptyDeck = new Player(name, siegeZone, distanceZone, meleeZone, gems, List(), initialHand)
    val handBefore = playerWithEmptyDeck.initialHand.size

    playerWithEmptyDeck.drawCard()

    assertEquals(playerWithEmptyDeck.initialHand.size, handBefore)
  }

  /**
   * test case: verifies that a player can successfully play a card from their hand into the appropriate zone.
   * the card is removed from the hand and added to the zone.
   * checks the success message, hand size reduction, and that the hand no longer contains the played card.
   */
  test("A player can play a card from their hand") {
    val cardToPlay: Card = initialHand(0)
    val handBefore: Int = player.initialHand.size
    val appropriateZone = player.siegeZone  // mage is siege

    val result = player.playCard(cardToPlay, appropriateZone)

    assertEquals(result, "new card added to siege area")
    assertEquals(player.initialHand.size, handBefore - 1)
    assert(!player.initialHand.contains(cardToPlay))
  }

  /**
   * test case: verifies that attempting to play a card not present in the hand fails.
   * the hand size should not change, and an appropriate error message is returned.
   */
  test("Playing a card not in the hand fails") {
    val nonExistentCard: Card = initialDeck(0)  // warrior is in the deck not in the hand
    val handBefore: Int = player.initialHand.size
    val appropriateZone = player.meleeZone  // warrior is melee

    val result: String = player.playCard(nonExistentCard, appropriateZone)

    assert(result == "you don't have this card")
    assertEquals(player.initialHand.size, handBefore)
  }

  /**
   * test case: verifies that attempting to play a card when the hand is empty fails.
   * returns an appropriate error message.
   */
  test("Playing a card with an empty hand fails") {
    val playerWithEmptyHand: Player = new Player(name, siegeZone, distanceZone, meleeZone, gems, initialDeck, List())
    val appropriateZone = player.meleeZone

    val result: String = playerWithEmptyHand.playCard(warrior, appropriateZone)

    assertEquals(result, "you don't have any cards")
  }

  /**
   * test case: verifies that playing a card into an incorrect zone fails.
   * for example, playing a siege card into a melee zone should return an error message.
   */
  test("Playing a card in wrong zone fails") {
    val cardToPlay: Card = initialHand(0)  // mage (asedio)
    val wrongZone = player.meleeZone  // incorret zone for asedio

    val result = player.playCard(cardToPlay, wrongZone)

    assertEquals(result, "we cant add this card here")

  }

  /**
   * test case: verifies that playing a card correctly modifies the target zone.
   * checks that the zone's card count increases after a successful play.
   * this test focuses on the side effect on the zone rather than just the player's hand.
   */
  test("we can modify the player's zones"){
    val cardToPlay: Card = initialHand(0)
    val handBefore: Int = player.initialHand.size
    //we have one card in siegeZone
    assertEquals(player.siegeZone.cards.size,1)


    val result = player.playCard(cardToPlay, player.siegeZone)

    assertEquals(result, "new card added to siege area")
    assertEquals(player.initialHand.size, handBefore - 1)
    assert(!player.initialHand.contains(cardToPlay))
    assertEquals(player.siegeZone.cards.size,2)



  }
}