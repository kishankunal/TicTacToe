package strategy;

import model.Board;
import model.Move;

public interface BotMoveStrategy {
    Move makeMove(Board board);
}
