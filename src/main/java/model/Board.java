package model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class Board {
    private List<List<Cell>> cells;

    public Board(int dimension) {
        this.cells = new ArrayList<>();
        for (int i = 0; i < dimension; i++) {
            this.cells.add(new ArrayList<>());
            for (int j = 0; j < dimension; j++) {
                this.cells.get(i).add(new Cell(i, j));
            }
        }
    }

    public void display(){
        for (int i = 0; i < cells.size(); i++) {
            for (int j = 0; j < cells.size(); j++) {
                if(cells.get(i).get(j).getCellState().equals(CellState.FREE)){
                    System.out.print(" - ");
                } else {
                    System.out.printf(" %s ", cells.get(i).get(j).getPlayer().getSymbol());
                }
            }
            System.out.println();
        }
    }
}
