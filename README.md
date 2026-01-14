I used the observer design pattern, in this way controller
can automatically notify when a game ends, without depending 
on player interaction, and this pattern makes it easy to extend new 
types of notifications. The implementation is in GameNotification.scala,
GameObserver.scala, and in the observer support within GameController.scala, 
and the actual notifications are primarily sent from RoundEndState.scala.

The console view is just a basic demonstration of 
the game flow, so it always produces the same result: the human 
player doesn't play real cards (only playCard() is called without
selecting any card or zone), so their strength is always 0.
The computer on the other hand, automatically plays the first card 
from their hand each turn in a deterministic way. this is why 
all rounds end the same way and both players keep losing gems
until they reach 0, always generating the same game.
