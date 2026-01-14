package controller

import controller.state._
import model.board.Board
import model.player.Player
import controller.events._

/**
 * Main controller responsible for managing the game flow.
 *
 * It coordinates:
 *  - Current game state (State Pattern)
 *  - Players and board
 *  - Round tracking and turn handling
 *  - Observer notifications for UI or tests
 *
 * The controller delegates behavior to the active GameState,
 * which defines how actions (play, pass, next) are handled.
 */
class GameController {

  /** Current game state. Starts in InitializingState. */
  var currentState: GameState = new InitializingState(this)

  /** Main board and players, created during initialization. */
  var board: Board = _
  var player1: Player = _
  var player2: Player = _

  /** Round number and index of the active player. */
  var currentRound: Int = 1
  var currentPlayerIndex: Int = 1

  /**
   * Switches to a new state and triggers its onEnter() logic.
   */
  def changeState(newState: GameState): Unit = {
    currentState = newState
    currentState.onEnter()
  }

  /** Delegated actions from UI or tests. */
  def playCard(): Unit = currentState.playCard()

  def passTurn(): Unit = currentState.passTurn()

  /** Starts the game by entering the initial state. */
  def startGame(): Unit = {
    currentState.onEnter()
  }

  /** Runs internal logic of the active state (e.g., CPU turn). */
  def next(): Unit = currentState.next()



  // -------------------------
  // Observer Pattern
  // -------------------------

  /** Registered observers for game events. */
  private var observers: List[GameObserver] = List()

  /** Adds an observer (e.g., UI listener). */
  def addObserver(obs: GameObserver): Unit =
    observers = obs :: observers

  /** Removes a previously registered observer. */
  def removeObserver(obs: GameObserver): Unit =
    observers = observers.filterNot(_ == obs)

  /** Sends a notification to all observers. */
  def notifyAllObservers(event: GameNotification): Unit =
    observers.foreach(_.onNotify(event))
}
