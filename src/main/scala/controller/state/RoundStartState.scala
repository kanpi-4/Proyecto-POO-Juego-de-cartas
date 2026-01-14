package controller.state

import controller.GameController

/** state executed at the beginning of every round.
 * it draws cards for both players, resets round conditions if needed,
 * decides who starts, and transitions to the player's turn.
 *
 * @param controller Main game controller managing state transitions.
 */
class RoundStartState(controller: GameController) extends GameState {

  /** called when the round starts.
   * draws cards based on the round numbr and sets the starting player.
   */
  override def onEnter(): Unit = {
    // Draw cards depending on the current round
    if (controller.currentRound == 1) {
      (1 to 10).foreach(_ => controller.player1.drawCard())
      (1 to 10).foreach(_ => controller.player2.drawCard())
    } else {
      (1 to 3).foreach(_ => controller.player1.drawCard())
      (1 to 3).foreach(_ => controller.player2.drawCard())
    }

    // Human player starts the round
    controller.currentPlayerIndex = 1

    controller.changeState(new PlayerTurnState(controller))
  }

  /** Not used in this state. */
  override def playCard(): Unit = {}

  /** Not used in this state. */
  override def passTurn(): Unit = {}

  /** Not used in this state. */
  override def next(): Unit = {}
}
