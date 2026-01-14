package controller.events

/**
 * observer trait for receiving game-related notifications.
 *
 * classes that implement this trait can subscribe to the game controller
 * and react to various events represented by [[GameNotification]].
 */
trait GameObserver {

  /**
   * handles an incoming game notification.
   *
   * @param event The event that has occurred in the game.
   */
  def onNotify(event: GameNotification): Unit
}


