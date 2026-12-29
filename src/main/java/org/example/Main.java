package org.example;

import org.example.Classes.*;
import org.example.Services.Board;
import org.example.Services.Game;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1. Two players: Asha with X, Ravi with O
        Player playerOne = new Player("Asha", Mark.O);
        Player playerTwo = new Player("Ravi", Mark.X);
        // 2. A board of size 3, then the game
        Board board = new Board(3);
        // 3. Play (0,0) (1,0) (0,1) (1,1) (0,2)
        Game game = new Game(playerOne, playerTwo, board);
        game.playTurn(0, 0);
        game.playTurn(0, 1);
        game.playTurn(0, 2);
        game.playTurn(1, 1);
        game.playTurn(1, 0);
        game.playTurn(1, 2);
        game.playTurn(2, 1);
        game.playTurn(2, 0);
        game.playTurn(2, 2);
        // 4. Announce the result, using the code above
        if (game.getStatus() == GameStatus.WIN) {
            System.out.println(game.getCurrentPlayer().getName() + " has won!");
        }
        if (game.getStatus() == GameStatus.DRAW) {
            System.out.println("Game is Draw");
        }
        // 5. Try one more move at (2,2)
        game.playTurn(2,2);
    }
}