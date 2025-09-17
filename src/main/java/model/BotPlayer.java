package model;

import factory.BotMoveStrategyFactory;
import strategy.BotMoveStrategy;

import java.util.Scanner;

public class BotPlayer extends Player{
    private final Level level;
    public BotPlayer(String name, Character symbol, int id, PlayerType playerType, Level level, Scanner sc) {
        super(name, symbol, id, playerType, sc);
        this.level = level;
    }

    public Move makeMove(Board board){

        BotMoveStrategy botMoveStrategy = BotMoveStrategyFactory.getBotMoveStrategy(this.level);
        return botMoveStrategy.makeMove(board);
    }

}
