package model;

import exception.DuplicateSymbolException;
import exception.NumberOfPlayersException;
import model.constants.PlayerType;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Game {
    private Board board;
    List<Player> players;
    private Player currentPlayer;
    private GameStatus gameStatus;
    private List<Move> move;
    private List<Board> boardStates;
    private int numberOfMaps;
    private int numberOfUndoMoves;

    private Game(Board board, List<Player> players, Player player, GameStatus gameStatus, List<Move> move, List<Board> boardStates, int numberOfMaps) {
        this.board = board;
        this.players = players;
        this.currentPlayer = player;
        this.gameStatus = gameStatus;
        this.move = move;
        this.boardStates = boardStates;
        this.numberOfMaps = numberOfMaps;
    }

    public int getNumberOfUndoMoves() {
        return numberOfUndoMoves;
    }

    public void setNumberOfUndoMoves(int numberOfUndoMoves) {
        this.numberOfUndoMoves = numberOfUndoMoves;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player currentPlayer) {
        this.currentPlayer = currentPlayer;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public void setGameStatus(GameStatus gameStatus) {
        this.gameStatus = gameStatus;
    }

    public List<Move> getMove() {
        return move;
    }

    public void setMove(List<Move> move) {
        this.move = move;
    }

    public List<Board> getBoardStates() {
        return boardStates;
    }

    public void setBoardStates(List<Board> boardStates) {
        this.boardStates = boardStates;
    }

    public int getNumberOfMaps() {
        return numberOfMaps;
    }

    public void setNumberOfMaps(int numberOfMaps) {
        this.numberOfMaps = numberOfMaps;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private Board board;
        List<Player> players;
        private Player currentPlayer;
        private GameStatus gameStatus;
        private List<Move> move = new ArrayList<>();
        private List<Board> boardStates;
        private int numberOfMaps;

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder setBoard(Board board) {
            this.board = board;
            return this;
        }

        public Builder setCurrentPlayer(Player currentPlayer) {
            this.currentPlayer = currentPlayer;
            return this;
        }

        public Builder setGameStatus(GameStatus gameStatus) {
            this.gameStatus = gameStatus;
            return this;
        }

        public Builder setMove(List<Move> move) {
            this.move = move;
            return this;
        }

        public Builder setBoardStates(List<Board> boardStates) {
            this.boardStates = boardStates;
            return this;
        }

        public Builder setNumberOfMaps(int numberOfMaps) {
            this.numberOfMaps = numberOfMaps;
            return this;
        }
        private void validateUniqueSymbols(){
            Set<Character> symbols = new HashSet<>();
            for(Player p : players){
                symbols.add(p.getSymbol());
            }
            if(symbols.size() != players.size()){
                throw new DuplicateSymbolException("Duplicate symbols found");
            }
        }
        private void validate() {
            validateUniqueSymbols();
            //check the number of player == n-1
            if(players.size()!=board.getDimension()-1){
                throw new NumberOfPlayersException("The number of players must equal the dimension of the board");
            }
            int c=0;
            for(Player p : players){
                if(p.getPlayerType()== PlayerType.BOT){
                    c++;
                }
                if(c>1){
                    throw new NumberOfPlayersException("The number of bot player can't be more than 1");
                }
            }
        }
        public Game build() {
            validate();
            return new Game(board, players, currentPlayer, gameStatus, move, boardStates, numberOfMaps);
        }
    }
}
