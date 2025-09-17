package model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Scanner;

@Data
@AllArgsConstructor
public class Player {
    private String name;
    private Character symbol;
    private int id;
    private PlayerType playerType;
    private Scanner sc;

    public Move makeMove(Board board){
        System.out.println("Please enter your move (row, col): ");
        int row = sc.nextInt();
        int col = sc.nextInt();
        return new Move(new Cell(row, col));
    }
}
