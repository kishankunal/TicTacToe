package controller;

import model.*;

import java.util.Scanner;

public class BoardController {
    private final Scanner sc ;
    public BoardController(Scanner sc) {
        this.sc = sc;
    }

    public Move executeMove(Game game) {
        Player currentPlayer = game.getPlayers().get(game.getNextPlayerIndex());
        System.out.println("It's " + currentPlayer.getName() + "'s turn to make a move.");

        Move proposedMove = currentPlayer.makeMove(game.getBoard());
        Cell targetCell = validateMoveAndGetCell(proposedMove, game.getBoard());

        targetCell.setPlayer(currentPlayer);
        targetCell.setCellState(CellState.OCCUPIED);

        game.getBoard().display();

        return Move.builder().cell(targetCell).build();
    }

    private Cell validateMoveAndGetCell(Move move, Board board) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        if (row < 0 || row >= board.getCells().size() || col < 0 || col >= board.getCells().size()) {
            throw new IllegalArgumentException("Move is out of board bounds.");
        }

        Cell cell = board.getCells().get(row).get(col);
        if (cell.getCellState() == CellState.OCCUPIED) {
            throw new IllegalArgumentException("The cell at (" + row + ", " + col + ") is already occupied.");
        }
        return cell;
    }
}
