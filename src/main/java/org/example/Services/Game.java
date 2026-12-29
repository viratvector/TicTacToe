package org.example.Services;

import org.example.Classes.GameStatus;
import org.example.Classes.Player;

public class Game {
    private final Player playerOne;
    private final Player playerTwo;
    private final Board board;
    private Player currentPlayer;
    private GameStatus status;

    public GameStatus getStatus() {
        return status;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Game(Player playerOne, Player playerTwo, Board board) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
        this.board = board;
        currentPlayer = playerOne;
        status = GameStatus.IN_PROGRESS;
    }

    public void playTurn(int row, int col) {
        // 1. If the match is already over, refuse
        if(status != GameStatus.IN_PROGRESS) {
            throw new IllegalStateException("Game is already over");
        }
        // 2. Ask the board to place the current player's mark
        board.placeMark(row, col, currentPlayer.getMark());
        // 3. If that mark has won, update the status and stop
        if(board.hasWon(currentPlayer.getMark())) {
            status = GameStatus.WIN;
//            System.out.println(currentPlayer.getMark() + " has won the game");
            return;
        }
        // 4. If the board is full, update the status and stop
        if(board.isFull()) {
            status = GameStatus.DRAW;
//            System.out.println("Game is DRAW");
            return;
        }
        // 5. Otherwise, switch to the other player
        currentPlayer = currentPlayer == playerOne ? playerTwo : playerOne;
    }
}
