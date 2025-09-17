package strategy.BotMoveStrategyImpl;

import model.Board;
import model.Cell;
import model.CellState;
import model.Move;
import strategy.BotMoveStrategy;

import java.util.List;

public class EasyBotMoveStrategy implements BotMoveStrategy {

    @Override
    public Move makeMove(Board board) {
        System.out.println("EasyBotMoveStrategy executing ......");

        // Iterate through the board to find the first empty cell
        int boardSize = board.getCells().size();
        List<List<Cell>> cells = board.getCells();
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (cells.get(i).get(j).getCellState().equals(CellState.FREE)) {
                    // Return the move for the first empty cell found.
                    return Move.builder().cell(new Cell(i, j)).build();
                }
            }
        }
        // This case should not be reached in a valid game.
        return null;
    }
}
