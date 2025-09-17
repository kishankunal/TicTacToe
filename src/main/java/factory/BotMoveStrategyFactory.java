package factory;

import model.Level;
import strategy.BotMoveStrategy;
import strategy.BotMoveStrategyImpl.EasyBotMoveStrategy;
import strategy.BotMoveStrategyImpl.HardBotMoveStrategy;
import strategy.BotMoveStrategyImpl.MediumBotMoveStrategy;

public class BotMoveStrategyFactory {
    public static BotMoveStrategy getBotMoveStrategy(Level level) {
        return switch (level) {
            case EASY -> new EasyBotMoveStrategy();
            case MEDIUM -> new MediumBotMoveStrategy();
            case HARD -> new HardBotMoveStrategy();
        };
    }
}
