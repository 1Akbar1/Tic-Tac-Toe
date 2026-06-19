package service.botPlayingStrategy;

import model.constants.BotDifficultyLevel;

public class BotPlayingStrategyFactory {
    public static BotPlayingStrategy getBotPlayingStrategy(BotDifficultyLevel botDifficultyLevel)
    {
        //switch case based strategy
        return new RandomBotPlayingStrategy();
    }
}
