package controller.state
import controller.events._

import controller.GameController

/** state responsible for resolving the end of a round.
 * it calculates each player's total strength, updates gem counts,
 * notifies observers, and determines whether the game or round continues.
 *
 * @param controller Main controller handling game flow and state transitions.
 */
class RoundEndState(controller: GameController) extends GameState {

  /** Executed when entering the round-end state.
   * computes board strength, adjusts gems, sends observer notifications,
   * checks for game over, and transitions to the next state accordingly.
   */
  override def onEnter(): Unit = {

    val p1 = controller.player1
    val p2 = controller.player2

    val p1Strength =
      p1.meleeZone.cards.map(_.strength).sum +
        p1.distanceZone.cards.map(_.strength).sum +
        p1.siegeZone.cards.map(_.strength).sum

    val p2Strength =
      p2.meleeZone.cards.map(_.strength).sum +
        p2.distanceZone.cards.map(_.strength).sum +
        p2.siegeZone.cards.map(_.strength).sum

    // GEM ADJUSTMENTS + OBSERVER NOTIFICATIONS

    if (p1Strength == p2Strength) {
      p1.gems -= 1
      p2.gems -= 1
      controller.notifyAllObservers(GemsChanged(p1.name, p1.gems))
      controller.notifyAllObservers(GemsChanged(p2.name, p2.gems))

    } else if (p1Strength > p2Strength) {
      p2.gems -= 1
      controller.notifyAllObservers(GemsChanged(p2.name, p2.gems))

    } else {
      p1.gems -= 1
      controller.notifyAllObservers(GemsChanged(p1.name, p1.gems))
    }

    // GAME OVER CHECK
    if (p1.gems == 0 || p2.gems == 0) {
      controller.notifyAllObservers(GameEnded)
      controller.changeState(new FinalState(controller))
    } else {
      controller.notifyAllObservers(RoundEnded)
      controller.currentRound += 1
      controller.changeState(new RoundStartState(controller))
    }
  }

  /** Not used in this state. */
  override def playCard(): Unit = {}

  /** Not used in this state. */
  override def passTurn(): Unit = {}

  /** Not used in this state. */
  override def next(): Unit = {}
}
