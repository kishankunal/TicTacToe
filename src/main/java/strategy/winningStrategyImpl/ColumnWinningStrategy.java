package strategy.winningStrategyImpl;

import model.Board;
import model.CellState;
import model.Move;
import strategy.WinningStrategy;

public class ColumnWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWin(Board board, Move move) {
        int col = move.getCell().getCol();

        for (int i = 0; i < board.getCells().size(); i++) {
            if(board.getCells().get(i).get(col).getCellState() != CellState.OCCUPIED
                    || board.getCells().get(i).get(col).getPlayer() != move.getCell().getPlayer()) {
                return false;
            }
        }
        return true;
    }
}
