package strategy.winningStrategyImpl;

import model.Board;
import model.CellState;
import model.Move;
import strategy.WinningStrategy;

public class DiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean checkWin(Board board, Move move) {
        for(int i = 0, j = 0; i<board.getCells().size() && j<board.getCells().size(); i++, j++) {
            if(board.getCells().get(i).get(j).getCellState() != CellState.OCCUPIED
                    || board.getCells().get(i).get(j).getPlayer()!=move.getCell().getPlayer()) {
                return false;
            }
        }
        return true;
    }
}
