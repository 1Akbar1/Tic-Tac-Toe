package model;

import model.constants.PlayerType;

public class Player {
    private char symbol;
    private int id;
    private String name;
    private PlayerType playerType;

    public boolean isUndoDone() {
        return undoDone;
    }

    public void setUndoDone(boolean undoDone) {
        this.undoDone = undoDone;
    }

    private boolean undoDone;

    public Player() {
    }

    public Player(char symbol, int id, String name, PlayerType playerType) {
        this.symbol = symbol;
        this.id = id;
        this.name = name;
        this.playerType = playerType;
        this.undoDone = false;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PlayerType getPlayerType() {
        return playerType;
    }

    public void setPlayerType(PlayerType playerType) {
        this.playerType = playerType;
    }
}
