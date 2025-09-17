package strategy.BotMoveStrategyImpl;

import model.Board;
import model.Move;
import strategy.BotMoveStrategy;

import java.util.Random;

public class HardBotMoveStrategy implements BotMoveStrategy {
    private final Random random = new Random();
    @Override
    public Move makeMove(Board board) {
        System.out.println("HARDBotMoveStrategy.makeMove");
        // TODO implement the hard level move strategy
        return null;
    }
}
