package strategy.winningStrategyImpl;

import model.Board;
import model.CellState;
import model.Move;
import strategy.WinningStrategy;

public class RowWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWin(Board board, Move move) {
        int row = move.getCell().getRow();

        for (int i = 0; i < board.getCells().size(); i++) {
            if(board.getCells().get(row).get(i).getCellState() != CellState.OCCUPIED
                    || board.getCells().get(row).get(i).getPlayer()!=move.getCell().getPlayer()) {
                return false;
            }
        }
        return true;
    }
}
