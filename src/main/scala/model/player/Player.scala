package model.player

import model.board.Board
import model.board.AdditionalZone
import model.board.DistanceZone
import model.board.MeleeZone
import model.board.SiegeZone
import model.board.Zone

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard


//a player have the principal atributes, and can play card, for this we use function already defined
//with double dispatch in zone and card
class Player(
    val name: String,
    var siegeZone: SiegeZone,
    var distanceZone: DistanceZone,
    var meleeZone: MeleeZone,
    var gems: Int,
    var initialDeck: List[Card],
    var initialHand: List[Card]
    ) {

  /** steal a card form the deck */
  def drawCard(): Unit = {
    if (initialDeck.nonEmpty) {
      val cardDrawn = initialDeck.head
      initialDeck = initialDeck.tail
      initialHand = initialHand :+ cardDrawn
    }
  }

  /**
   * we play a card from the hand if we have it
   * we try to add this card to the zone
   * it returns a message with the result
   */
  def playCard(card: Card, zone: Zone): String = {
    if (initialHand.isEmpty) {
      return "you don't have any cards"
    }

    if (!initialHand.contains(card)) {
      return "you don't have this card"
    }




    // we try to add the card in the correct place
    val result=zone.add(card)
    if (result!="we cant add this card here"){
      // Remover carta de la mano
      initialHand = initialHand.filterNot(_ == card)
      result
    }
    else {
      result
    }
  }
}
