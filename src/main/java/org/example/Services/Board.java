package org.example.Services;

import org.example.Classes.Mark;

public class Board {
    private final int size;
    private final Mark[][] cells;
    private int marked;
    private final int rowTotal[];
    private final int colTotal[];
    private int mainDiagonal;
    private int antiDiagonal;
    private Mark winner;

    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be positive");
        }
        this.size = size;
        this.cells = new Mark[size][size];
        marked = 0;
        this.rowTotal = new int[size];
        this.colTotal = new int[size];
        mainDiagonal = 0;
        antiDiagonal = 0;
    }

    public void placeMark(int row, int col, Mark mark) {
        if(row < 0 || row >= size || col < 0 || col >= size) {
            throw new IllegalArgumentException("Mark on this position is not possible");
        }
        else if(cells[row][col] != null) {
            throw new IllegalStateException("This block is already occupied");
        }
        cells[row][col] = mark;
        marked++;

        int value = mark == Mark.X ? 1 : -1;
        rowTotal[row] += value;
        colTotal[col] += value;
        if(row == col) {
            mainDiagonal += value;
        }
        if(row + col == size - 1) {
            antiDiagonal += value;
        }
        if (completesLine(row, col)) {
            winner = mark;
        }
    }

    private boolean completesLine(int row, int col) {
        return (Math.abs(rowTotal[row]) == size || Math.abs(colTotal[col]) == size ||
                Math.abs(mainDiagonal) == size || Math.abs(antiDiagonal) == size);
    }

    public boolean isFull() {
        return marked == size * size;
    }

    public boolean hasWon(Mark mark) {
        return winner == mark;
    }
}
