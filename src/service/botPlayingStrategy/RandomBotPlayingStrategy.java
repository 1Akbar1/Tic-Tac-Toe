package service.botPlayingStrategy;

import exception.GameDrawException;
import model.Board;
import model.Cell;
import model.Move;
import model.Player;
import model.constants.CellState;

import java.util.List;

public class RandomBotPlayingStrategy implements BotPlayingStrategy {

    @Override
    public Move makeMove(Board board, Player player) {
        List<List<Cell>> matrix = board.getMatrix();

        for (int i = 0; i < matrix.size(); i++) {
            for (int j = 0; j < matrix.get(i).size(); j++) {
                if(matrix.get(i).get(j).getCellState()== CellState.EMPTY){
                    matrix.get(i).get(j).setCellState(CellState.FILLED);
                    matrix.get(i).get(j).setPlayer(player);
                    return new Move(matrix.get(i).get(j),player);
                }
            }
        }
        throw new GameDrawException("All Cells are full");
    }
}
