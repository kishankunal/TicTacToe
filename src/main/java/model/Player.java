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
        System.out.println("Please enter row no ");
        int row = sc.nextInt();
        System.out.println("Please enter col no");
        int col = sc.nextInt();
        return new Move(new Cell(row, col));
    }
}
