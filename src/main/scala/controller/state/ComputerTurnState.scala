package controller.state

import controller.GameController
import model.card.{UnitCard, WeatherCard}

/**
 * represents the state in which the CPU (computer player) takes its turn.
 *
 * the CPU acts automatically based on the project rules.  
 * the logic is executed entirely when [[next()]] is called, ensuring that
 * tests such as `ComputerTurnStateTest` work correctly by triggering
 * CPU behavior explicitly.
 *
 * @param controller the main game controller used to access players, zones,
 *                   the board, and to change states.
 */
class ComputerTurnState(controller: GameController) extends GameState {

  /**
   * called when the state is entered.
   * CPU performs no action upon entering this state.
   */
  override def onEnter(): Unit = {}

  /**
   * humans never play cards during the computer's turn,
   * so this method performs no action.
   */
  override def playCard(): Unit = {}

  /**
   * passing the turn is not allowed or applicable for the computer here.
   */
  override def passTurn(): Unit = {}

  /**
   * executes the automated CPU logic for this turn.
   *
   * behavior rules:
   *
   *  - **Rule 1:** If CPU's board strength + potential strength from unplayed
   *    unit cards is greater than the human's strength, the CPU will attempt
   *    to play its first available unit card. If the first card is a weather
   *    card instead, it will play that.
   *
   *  - **Rule 2:** If Rule 1 does not trigger, the CPU attempts to play the
   *    first available weather card.
   *
   *  - If no weather card can be played and Rule 1 failed, the round ends.
   *
   * After playing a card, control is returned to the human player by switching
   * to [[PlayerTurnState]]. If the CPU plays nothing, the state switches to
   * [[RoundEndState]].
   */
  override def next(): Unit = {

    val cpu   = controller.player2
    val human = controller.player1

    // Compute board strength
    val cpuStrength =
      cpu.meleeZone.cards.map(_.strength).sum +
        cpu.distanceZone.cards.map(_.strength).sum +
        cpu.siegeZone.cards.map(_.strength).sum

    val humanStrength =
      human.meleeZone.cards.map(_.strength).sum +
        human.distanceZone.cards.map(_.strength).sum +
        human.siegeZone.cards.map(_.strength).sum

    // Potential adds strength of unplayed unit cards
    val cpuPotential = cpu.initialHand.collect {
      case u: UnitCard => u.strength
    }.sum

    // RULE 1: Play a card if CPU total potential strength wins the matchup
    if (cpuStrength + cpuPotential > humanStrength) {
      cpu.initialHand.headOption match {
        case Some(unit: UnitCard) =>
          val zone = unit.classification match {
            case "melee"    => cpu.meleeZone
            case "distance" => cpu.distanceZone
            case "siege"    => cpu.siegeZone
            case _          => cpu.meleeZone
          }
          cpu.playCard(unit, zone)

        case Some(weather: WeatherCard) =>
          cpu.playCard(weather, controller.board.weatherZone)

        case _ => // No playable card
      }

      controller.changeState(new PlayerTurnState(controller))
      return
    }

    // RULE 2: Attempt to play a weather card
    val weatherCard = cpu.initialHand.collectFirst {
      case w: WeatherCard => w
    }

    weatherCard match {
      case Some(w) =>
        cpu.playCard(w, controller.board.weatherZone)
        controller.changeState(new PlayerTurnState(controller))

      case None =>
        controller.changeState(new RoundEndState(controller))
    }
  }
}

