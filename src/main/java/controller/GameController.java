package controller;

import model.*;
import strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameController {
    private final Scanner sc ;

    public GameController(Scanner sc) {
        this.sc = sc;
    }

    public Game startGame() {
        System.out.println("Game is started...");

        Board board = createBoard();
        List<Player> players = createPlayers();

        return new Game(board, players);
    }

    private Board createBoard() {
        System.out.println("What size of the board do you want to play on?");
        int n = sc.nextInt();
        if (n < 3) {
            throw new IllegalArgumentException("Board size cannot be less than 3.");
        }
        return new Board(n);
    }

    private List<Player> createPlayers() {
        System.out.println("What is the number of players?");
        int numberOfPlayers = sc.nextInt();
        if (numberOfPlayers < 2) {
            throw new IllegalArgumentException("No of player cannot be less than 2.");
        }
        List<Player> playersList = new ArrayList<>();

        for (int i = 0; i < numberOfPlayers; i++) {
            System.out.printf("\nPlease enter details for Player %d:\n", i + 1);
            playersList.add(createSinglePlayer(i));
        }

        return playersList;
    }

    private Player createSinglePlayer(int playerId) {
        System.out.print("Name: ");
        String name = sc.next();
        System.out.print("Symbol: ");
        char symbol = sc.next().charAt(0);
        System.out.print("Is this player a bot? (Y/N): ");
        char playerChoice = Character.toUpperCase(sc.next().charAt(0));

        if (playerChoice == 'Y') {
            return createBotPlayer(name, symbol, playerId);
        } else {
            return new Player(name, symbol, playerId, PlayerType.HUMAN, sc);
        }
    }

    private BotPlayer createBotPlayer(String name, char symbol, int playerId) {
        System.out.println("Please enter the bot's level:");
        System.out.println("1 - Easy");
        System.out.println("2 - Medium");
        System.out.println("3 - Hard");
        int levelInput = sc.nextInt();

        Level botLevel = switch (levelInput) {
            case 1 -> Level.EASY;
            case 2 -> Level.MEDIUM;
            case 3 -> Level.HARD;
            default -> throw new IllegalArgumentException("Invalid bot level entered.");
        };
        return new BotPlayer(name, symbol, playerId, PlayerType.BOT, botLevel, sc);
    }




    public void checkWin(Game game, Move move) {
        for(WinningStrategy strategy : game.getWinningStrategies()){
            if(strategy.checkWin(game.getBoard(), move)){
                game.setGameState(GameState.END);
                game.setWinner(game.getPlayers().get(game.getNextPlayerIndex()));
            }
        }
    }

    public void endGame(Game game) {
        System.out.println();
        System.out.println("Game has Ended");
        if(game.getGameState().equals(GameState.END)){
            System.out.println("Winner is " + game.getWinner().getName());
        } else {
            System.out.println("No one has won the game, Its ended in draw.........");
        }

    }

    public void checkDraw(Game game) {
        if(game.getGameState().equals(GameState.END)){
            return;
        }
        int rows = game.getBoard().getCells().size();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < rows; j++) {
                if(game.getBoard().getCells().get(i).get(j).getCellState().equals(CellState.FREE)){
                    return;
                }
            }
        }
        game.setGameState(GameState.DRAW);
    }

    public boolean checkIfUndo(Game game, Move move) {
        System.out.println("Do you want to undo your move ? (Y/N): ");
        char playerChoice = Character.toUpperCase(sc.next().charAt(0));

        if (playerChoice == 'Y') {
            Cell cell = move.getCell();
            cell.setCellState(CellState.FREE);
            cell.setPlayer(null);
            game.getBoard().display();
            return true;
        }
        return false;
    }
}
