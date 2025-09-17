package strategy;

import model.Board;
import model.Move;

public interface WinningStrategy  {
    boolean checkWin(Board board, Move move);
}
