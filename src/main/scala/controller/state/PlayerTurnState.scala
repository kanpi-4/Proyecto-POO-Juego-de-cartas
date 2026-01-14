package controller.state

import controller.GameController

/** state in which the human player decides whether to play a card or pass.
 * the state transitions to the computer's turn after the player's action.
 *
 * @param controller Reference to the main game controller managing the flow.
 */
class PlayerTurnState(controller: GameController) extends GameState {

  /** triggered when the human player attempts to play a card.
   * the actual card-playing logic occurs elsewhere (UI or controller).
   * after playing, the game moves to the computer's turn.
   */
  override def playCard(): Unit = {
    controller.changeState(new ComputerTurnState(controller))
  }

  /** triggered when the human player passes their turn.
   * immediately transitions to the computer's turn.
   */
  override def passTurn(): Unit = {
    controller.changeState(new ComputerTurnState(controller))
  }

  /** no internal transition logic for this state. */
  override def next(): Unit = {}
}
