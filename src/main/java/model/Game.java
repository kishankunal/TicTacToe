package model;

import lombok.Data;
import strategy.*;
import strategy.winningStrategyImpl.ColumnWinningStrategy;
import strategy.winningStrategyImpl.DiagonalWinningStrategy;
import strategy.winningStrategyImpl.ReverseDiagonalWinningStrategy;
import strategy.winningStrategyImpl.RowWinningStrategy;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
public class Game {
    private Board board;
    private List<Player> players;
    private List<Move> moves;
    private int nextPlayerIndex;
    private Player winner;
    private GameState gameState;
    private List<WinningStrategy> winningStrategies;

    public Game(Board board, List<Player> players) {
        validatePlayers(players);
        this.board = board;
        this.players = players;
        this.moves = new ArrayList<>();
        this.nextPlayerIndex = 0;
        this.gameState = GameState.IN_PROGRESS;
        this.winningStrategies = List.of(
                new RowWinningStrategy(),
                new ColumnWinningStrategy(),
                new DiagonalWinningStrategy(),
                new ReverseDiagonalWinningStrategy());
    }

    private void validatePlayers(List<Player> players) {
        Set<Character> characters = new HashSet<>();
        int bots = 0;
        for(Player player : players){
            characters.add(player.getSymbol());
            if(player.getPlayerType().equals(PlayerType.BOT)) bots++;
        }
        if(bots > 1 || characters.size() != players.size() || players.size() < 2){
            throw new IllegalArgumentException();
        }
    }

    public void setNextPlayerIndex() {
        int n = this.getPlayers().size();
        this.setNextPlayerIndex((this.getNextPlayerIndex() + 1) % n);
    }

}
