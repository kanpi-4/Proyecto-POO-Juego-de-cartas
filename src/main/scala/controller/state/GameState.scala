package controller.state

import controller.GameController

/**
 * gameState is the base trait for all states in the game.
 * each specific state defines how it reacts to actions such as
 * playing a card, passing a turn, or moving to the next state.
 *
 * the game controller switches between these states to manage
 * the game flow (State Pattern).
 */
trait GameState {

  /**
   * called automatically when the controller enters this state.
   * states may override it to perform setup actions.
   */
  def onEnter(): Unit = {}

  /**
   * called when a player attempts to play a card.
   * Each state decides whether the action is allowed.
   */
  def playCard(): Unit

  /**
   * called when a player chooses to pass their turn.
   * behavior depends on the current state.
   */
  def passTurn(): Unit

  /**
   * internal method used by states to advance their logic,
   * usually invoked by the controller (e.g., CPU action).
   */
  def next(): Unit
}
