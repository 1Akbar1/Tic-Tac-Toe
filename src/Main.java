import controller.GameController;
import exception.GameDrawException;
import model.*;
import model.constants.BotDifficultyLevel;
import model.constants.PlayerType;
import service.GameService;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        GameService gameService= new GameService();
        Scanner sc = new Scanner(System.in);
        GameController gameController = new GameController(gameService);
        int id=1;
        List<Player> players = new ArrayList<Player>();
        System.out.println("Welcome to Tic-Tac-toe Game");
        System.out.println("Enter the dimension of the board:");
        int dimension = sc.nextInt();
        int noOfPlayers = dimension-1;
        System.out.println("Do you want bot in the game. Y for yes or N for no?");
        String botAnswer = sc.next();
        if(botAnswer.equalsIgnoreCase("Y")){
            Player botPlayer = new Bot(id++, "BOT", 'B', BotDifficultyLevel.MEDIUM);
            players.add(botPlayer);
        }
        while(id<dimension){
            System.out.println("Please enter the name of the player");
            String playerName = sc.next();
            System.out.println("Please enter the symbol of the player");
            char playerSymbol = sc.next().charAt(0);
            Player newPlayer = new Player(playerSymbol,id++,playerName, PlayerType.HUMAN);
            players.add(newPlayer);
        }
        Collections.shuffle(players);
        Board board = new Board(dimension);
        Game game = gameController.createGame(board,players);
        int playerIndex = -1;
        while(game.getGameStatus().equals(GameStatus.IN_PROGRESS)){
            System.out.println("Current board status");
            gameController.displayBoard(game);
            playerIndex++;
            playerIndex %= players.size();
            if(players.get(playerIndex).getPlayerType().equals(PlayerType.HUMAN)) {
                System.out.println("Do you want to undo the game?" + players.get(playerIndex).getName() + " Enter Y for Yes and N for No");
                String undoAnswer = sc.next();
                if (undoAnswer.equalsIgnoreCase("Y")) {
                    System.out.println("Enter the number of undo moves");
                    int undoMoves = sc.nextInt();
                    Board board1 = gameController.undo(game, players.get(playerIndex), undoMoves);
                    board1.displayBoard();
                }
            }
            Move move = gameController.executeMove(game,players.get(playerIndex));
            game.getMove().add(move);
            game.getBoardStates().add(game.getBoard());
            try {
                Player player = gameController.checkWinner(game, move);
                if (player != null) {
                    System.out.println("Player " + player.getName() + " won!");
                    break;
                }
            }catch (GameDrawException exception){
                System.out.println("Game is drawn");
                break;
            }
        }
        System.out.println("Final board state: ");
        gameController.displayBoard(game);
        System.out.println("Do you want to watch the replay? Enter Y for Yes and N for No");
        String watch = sc.next();
        if(watch.equalsIgnoreCase("Y")){
            gameController.replay(game);
        }
    }
}