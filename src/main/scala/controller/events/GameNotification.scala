package controller.events

/**
 * represents a notification within the game system.
 *
 * this sealed trait defines the different kinds of events that may occur
 * during the execution of the game, allowing exhaustive pattern matching.
 */
sealed trait GameNotification

/**
 * notification indicating that the game has ended.
 */
case object GameEnded extends GameNotification

/**
 * notification indicating that the current round has ended.
 */
case object RoundEnded extends GameNotification

/**
 * notification indicating that a player's number of gems has changed.
 *
 * @param playerName Name of the player whose gem count has changed.
 * @param newGems    The updated gem count for the player.
 */
case class GemsChanged(playerName: String, newGems: Int) extends GameNotification

/**
 * a generic notification carrying an arbitrary message.
 *
 * @param msg The informational message associated with this notification.
 */
case class GenericNotification(msg: String) extends GameNotification
