package service.winnerDrawCheckStrategy;

import exception.GameDrawException;
import model.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class WinnerCheckStrategy implements WinningCheckStrategy {
    private int dimension;
    private int eligibleMaps;
    private List<HashMap<Character, Integer>> rowHashMap;
    private List<HashMap<Character, Integer>> columnHashMap;
    private HashMap<Character, Integer> leftDiagonal;
    private HashMap<Character, Integer> rightDiagonal;
    private HashMap<Character, Integer> cornerMap;
    private static WinnerCheckStrategy instance;

    public static WinnerCheckStrategy getInstance(int dimension){
        if(instance==null){
            instance = new WinnerCheckStrategy(dimension);
        }
        return instance;
    }

    public WinnerCheckStrategy(int dimension) {
        this.dimension = dimension;
        this.eligibleMaps=2*dimension+3;
        this.rowHashMap = new ArrayList<>();
        this.columnHashMap = new ArrayList<>();
        this.leftDiagonal = new HashMap<>();
        this.rightDiagonal = new HashMap<>();
        this.cornerMap = new HashMap<>();
        for (int i = 0; i < this.dimension; i++) {
            this.rowHashMap.add(new HashMap<>());
            this.columnHashMap.add(new HashMap<>());
        }
    }

    @Override
    public Player checkWinner(Board board, Move lastMove) {
        Player lastplayer = lastMove.getPlayer();
        Cell lastcell = lastMove.getCell();
        int row = lastcell.getRow();
        int col = lastcell.getCol();
        char symbol = lastplayer.getSymbol();
        boolean hasWinner = checkAndUpdateMap(rowHashMap.get(row),symbol,dimension)
                || checkAndUpdateMap(columnHashMap.get(col),symbol,dimension)
                || (checkLeftDiagonal(row,col) && checkAndUpdateMap(leftDiagonal,symbol,dimension))
                || (checkRightDiagonal(row,col) && checkAndUpdateMap(rightDiagonal,symbol,dimension))
                || (checkCorner(row,col) && checkAndUpdateMap(cornerMap,symbol,4));
        if (hasWinner) {
            return lastplayer;
        }
        if(checkForDraw()){
            throw new GameDrawException("Game Draw");
        }
        return null;
    }

    private boolean checkForDraw() {
        return eligibleMaps==0;
    }

    private boolean checkLeftDiagonal(int row, int column) {
        return row==column;
    }
    private boolean checkRightDiagonal(int row, int column) {
        return row+column==dimension-1;
    }
    private boolean checkCorner(int row, int column) {
        return (row==0 && column==0)||
                (row==dimension-1 && column==dimension-1)||
                (row==0 && column==dimension-1)||
                (row==dimension-1 && column==0);
    }
    private boolean checkAndUpdateMap(HashMap<Character,Integer> map, char symbol, int d) {
        if(map.containsKey(symbol)) {
            map.put(symbol, map.get(symbol) + 1);
            if(map.size() == 2) {
                eligibleMaps--;
            }
            return map.get(symbol)==d;
        }else{
            map.put(symbol, 1);
        }
        return false;
    }
}
