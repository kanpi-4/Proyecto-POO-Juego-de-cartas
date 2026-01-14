package model.board

import model.card.Card
import model.card.UnitCard
import model.card.WeatherCard
import model.player.Player

/**
 * represents the main board where the entire game takes place.
 *
 * the Board does not implement any game logic by itself — 
 * it simply delegates actions to the players and uses the zones
 * already defined in the model. 
 *
 * the weather zone is handled separately since weather cards
 * do not belong to the normal combat zones.
 *
 * @param player1     human player
 * @param player2     CPU player
 * @param weatherZone zone dedicated to weather effects
 */
class Board(
             var player1: Player,
             var player2: Player,
             var weatherZone: AdditionalZone,
           ) {

  /**
   * delegates a turn action to player 1.
   * @return result message of the playCard operation.
   */
  def player1Turn(card: Card, zone: Zone): String =
    player1.playCard(card, zone)

  /**
   * delegates a turn action to player 2.
   * @return result message of the playCard operation.
   */
  def player2Turn(card: Card, zone: Zone): String =
    player2.playCard(card, zone)

  /**
   * plays a card from player 1 directly into the weather zone.
   */
  def player1InWeatherZone(card: Card): String =
    player1.playCard(card, this.weatherZone)

  /**
   * plays a card from player 2 directly into the weather zone.
   */
  def player2InWeatherZone(card: Card): String =
    player2.playCard(card, this.weatherZone)
}

