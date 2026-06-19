package service.winnerDrawCheckStrategy;

import model.Board;
import model.Move;
import model.Player;

public interface WinningCheckStrategy {
    Player checkWinner(Board board, Move lastMove);
}
