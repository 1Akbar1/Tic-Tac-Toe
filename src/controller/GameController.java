package controller;

import model.*;
import service.GameService;
import service.winnerDrawCheckStrategy.WinnerCheckStrategy;
import service.winnerDrawCheckStrategy.WinnerCheckStrategyFactory;

import java.util.ArrayList;
import java.util.List;

public class GameController {
    private final GameService  gameService;
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }
    public Game createGame(Board board, List<Player> players) {
        return Game.builder().setBoard(board).setPlayers(players)
                .setGameStatus(GameStatus.IN_PROGRESS)
                .setMove(new ArrayList<>())
                .setBoardStates(new ArrayList<>())
                .setCurrentPlayer(players.getFirst()).build();
    }
    public void displayBoard(Game game) {
        game.getBoard().displayBoard();
    }

    public Move executeMove(Game game, Player player) {
        return gameService.executeMove(game, player);
    }
    public Player checkWinner(Game game, Move lastPlayedMove) {
        WinnerCheckStrategy strategy = WinnerCheckStrategyFactory.getWinnerCheckStrategy(game.getBoard().getDimension());
        return strategy.checkWinner(game.getBoard(), lastPlayedMove);
    }

    public Board undo(Game game, Player player, int undoMoves) {
        if(game.getNumberOfUndoMoves()>=3){
            System.out.println("Out of undo moves");
            return game.getBoard();
        }
        if(!player.isUndoDone()){
            gameService.undo(game, undoMoves);
        }
        return game.getBoard();
    }
    public void replay(Game game){
        List<Board> boardStates = game.getBoardStates();
        for(Board board : boardStates){
            board.displayBoard();
        }
    }
}
