import controller.BoardController;
import controller.GameController;
import model.Game;
import model.GameState;
import model.Move;

import java.util.Scanner;


public class TicTacToe {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        GameController gameController = new GameController(sc);
        BoardController boardController = new BoardController(sc);
        Game game = gameController.startGame();

        while(game.getGameState().equals(GameState.IN_PROGRESS)){
            Move move = boardController.executeMove(game);
            if(!gameController.checkIfUndo(game, move)){
                gameController.checkWin(game, move);
                gameController.checkDraw(game);
                game.setNextPlayerIndex();
            }
            else {
                System.out.println("Last move removed from the board...");
            }

        }
        gameController.endGame(game);
    }
}
