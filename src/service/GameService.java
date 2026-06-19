package service;

import model.Cell;
import model.Game;
import model.Move;
import model.Player;
import model.constants.BotDifficultyLevel;
import model.constants.CellState;
import model.constants.PlayerType;
import service.botPlayingStrategy.BotPlayingStrategy;
import service.botPlayingStrategy.BotPlayingStrategyFactory;

import java.util.Scanner;

public class GameService {
    public Move executeMove(Game game, Player player) {
        Move move = null;
        if(player.getPlayerType().equals(PlayerType.HUMAN)){
            move=executeMoveHumanPlayer(game, player);
        }else{
            move=executeMoveBotPlayer(game, player);
        }
        return move;
    }
    public Move executeMoveHumanPlayer(Game game, Player player) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row for the target cell: " + player.getName());
        int row =  sc.nextInt();
        System.out.println("Enter the col for the target cell: " + player.getName());
        int col =  sc.nextInt();
        Cell playerMoveCell = game.getBoard().getMatrix().get(row).get(col);
        playerMoveCell.setPlayer(player);
        playerMoveCell.setCellState(CellState.FILLED);
        return new Move(playerMoveCell, player);
    }

    public Move executeMoveBotPlayer(Game game, Player player) {
        BotPlayingStrategy strategy = BotPlayingStrategyFactory.getBotPlayingStrategy(BotDifficultyLevel.MEDIUM);
        return strategy.makeMove(game.getBoard(), player);
    }

    public void undo(Game game, int undoMoves) {
        int moveCount = game.getMove().size()-undoMoves;
        game.setBoard(game.getBoardStates().get(moveCount));
    }
}
