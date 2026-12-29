# Tic-Tac-Toe: Low-Level Design in Java
 
An object-oriented Tic-Tac-Toe game for two players on an `n x n` board, with an O(1) win check after every move.
 
## Requirements
 
**In scope**
 
- Two human players, one using `X` and one using `O`, take turns.
- The board can be any size `n x n` (3 x 3 by default).
- A player wins by filling a complete row, column or diagonal.
- The game is a draw if the board fills up with no winner.
- An invalid move is refused, and the same player tries again.
- No moves are accepted once the game is over.
 
**Out of scope**
 
- Undoing a move
- A computer player
- Saving games
- Online play
 
## Classes
 
| Type | Kind | Responsibility |
|---|---|---|
| `Mark` | enum | The two possible marks: `X`, `O` |
| `GameStatus` | enum | The state of the match: `IN_PROGRESS`, `WIN`, `DRAW` |
| `Player` | class | Holds a player's name and mark |
| `Board` | class | Owns the cells, validates and places marks, detects a win or a full board |
| `Game` | class | Runs the match: whose turn it is, and when the game ends |
| `Main` | class | Creates the objects, plays the moves and prints the result |
 
`Game` has one `Board` and two `Player`s. Each `Player` has one `Mark`.
 
## How a turn works
 
`Game.playTurn(row, col)` does the following, in order:
 
1. Refuses the move if the game is already over.
2. Asks `Board` to place the current player's mark. `Board` refuses it if the position is off the board or already taken.
3. If that mark has won, sets the status to `WIN` and stops.
4. If the board is full, sets the status to `DRAW` and stops.
5. Otherwise, switches to the other player.
 
The win is checked before the full board, so a winning move on the last empty cell counts as a win. If a move is refused, the turn does not switch.
 
## Usage
 
```java
Player asha = new Player("Asha", Mark.X);
Player ravi = new Player("Ravi", Mark.O);
Game game = new Game(asha, ravi, new Board(3));
 
game.playTurn(0, 0);   // X
game.playTurn(1, 0);   // O
game.playTurn(0, 1);   // X
game.playTurn(1, 1);   // O
game.playTurn(0, 2);   // X completes the top row
 
if (game.getStatus() == GameStatus.WIN) {
    System.out.println(game.getCurrentPlayer().getName() + " has won!");
} else if (game.getStatus() == GameStatus.DRAW) {
    System.out.println("It's a draw");
}
```
 
Output:
 
```
Asha has won!
```
 
To run the project, open it in your IDE and run `Main`.
 
## Error handling
 
| Situation | Exception |
|---|---|
| Position is off the board | `IllegalArgumentException` |
| Board size is zero or negative | `IllegalArgumentException` |
| Cell is already taken | `IllegalStateException` |
| Game is already over | `IllegalStateException` |
 
## Design decisions
 
- **`Board` and `Game` are separate.** `Board` knows about cells, and `Game` knows about players and turns. Each has one reason to change.
- **`Board` protects its own data.** It has no setters and does not expose the grid, so `placeMark` is the only way to change a cell.
- **`Game` does not print.** It records the result and `Main` displays it, so the same `Game` could sit behind a different interface.
- **Enums for marks and status.** Only valid values can exist.
- **No design patterns.** There is one way to win and one type of player, so a pattern would add complexity without a benefit.
 
## Win detection
 
Scanning the whole board after each move costs O(n^2). Instead, `Board` keeps a running total for every row, every column and both diagonals. `X` adds `+1` and `O` adds `-1`, so a line is complete when its total reaches `n` or `-n`.
 
| | Scanning the board | Running totals |
|---|---|---|
| Time per move | O(n^2) | O(1) |
| Extra space | O(1) | O(n) |
 
The grid itself takes O(n^2) space in both cases.
 
**Assumption:** the `+1 / -1` totals work only with exactly two marks.
 
## Test cases
 
| Case | Moves | Expected |
|---|---|---|
| Row | (0,0) (1,0) (0,1) (1,1) (0,2) | X wins |
| Column | (0,1) (0,0) (1,1) (0,2) (2,1) | X wins |
| Main diagonal | (0,0) (0,1) (1,1) (0,2) (2,2) | X wins |
| Anti diagonal | (0,2) (0,0) (1,1) (2,2) (2,0) | X wins |
| Draw | (0,0) (0,1) (0,2) (1,1) (1,0) (1,2) (2,1) (2,0) (2,2) | Draw |
| Cell already taken | (0,0) (0,0) | `IllegalStateException` |
| Off the board | (3,3) | `IllegalArgumentException` |
| Move after the game ends | Row case, then (2,2) | `IllegalStateException` |
 
## Possible extensions
 
- **More than two players:** add the new marks to `Mark`, store the players in a `List<Player>`, move to the next one with `(currentIndex + 1) % players.size()`, and keep a separate count per mark for each line instead of a single total.
- **Computer player:** introduce an interface for choosing a move, with human and computer implementations (Strategy pattern).
