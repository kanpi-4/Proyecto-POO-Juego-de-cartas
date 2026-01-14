package controller.state

import controller.GameController

/**
 * finalState represents the last state of the game.
 * it is reached when at least one player has run out of gems.
 *
 * when entering this state, the winner is determined by checking
 * which player reached zero gems first. No further game actions
 * (playing cards, passing, or progressing state) are allowed.
 */
class FinalState(controller: GameController) extends GameState {

  /**
   * determines and prints the winner when the state is entered.
   */
  override def onEnter(): Unit = {
    val winner =
      if (controller.player1.gems == 0) controller.player2.name
      else controller.player1.name

    println(s"Game Over! Winner: $winner")
  }

  override def playCard(): Unit = {}
  override def passTurn(): Unit = {}
  override def next(): Unit = {}
}
