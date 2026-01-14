import controller.GameController
import controller.state.FinalState

@main def runGame(): Unit = {

  println("Starting Gwent-like game...\n")

  // Create the main game controller, which handles players, states, and turns
  val game = new GameController()

  // Initialize the game (deal cards, set initial state, etc.)
  game.startGame()

  /**
   * main game loop.
   * the loop continues UNTIL the game enters the FinalState.
   *
   * we avoid using `asInstanceOf` and instead rely on pattern matching
   * to check if the current state is FinalState.
   */
  while (game.currentState match { case _: FinalState => false; case _ => true }) {

    println(s"--- Round ${game.currentRound} ---")

    /**
     * HUMAN TURN
     * for the purposes of this demo, the human player plays automatically.
     * the controller internally chooses a card from the human hand and tries to play it.
     */
    println("Human plays automatically.")
    game.playCard()

    /**
     * CPU TURN
     * the controller handles the CPU move and round progression.
     */
    println("CPU turn...")
    game.next()

    /**
     * display both players' gems.
     * Gems represent the rounds each player has won.
     */
    println(s"Human gems = ${game.player1.gems}")
    println(s"CPU gems   = ${game.player2.gems}")

    println("-------------------------\n")
  }

  // Game has reached the final state
  println("GAME FINISHED.")
}
