package service.winnerDrawCheckStrategy;

public class WinnerCheckStrategyFactory {
    public static WinnerCheckStrategy getWinnerCheckStrategy(int dimension){
        return  WinnerCheckStrategy.getInstance(dimension);
    }
}
