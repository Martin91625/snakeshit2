/*
* File: SnakeMap.java
* Author: El Miri Martin
* Copyright: 2026, El Miri Martin
* Group: Szoft I/N
* Date: 2026-06-03
* Github: https://github.com/Martin91625/
* Licenc: MIT
*/

package com.example.models.map;

public class SnakeMap {
    
    final int ROW_COUNT, COL_COUNT;
    private Cell[][] cells;

    public SnakeMap(int rowCount, int colCount) {
        ROW_COUNT = rowCount;
        COL_COUNT = colCount;
        cells = new Cell[ROW_COUNT][COL_COUNT];

        for (int row = 0; row < ROW_COUNT; row++) {
            for (int column = 0; column < COL_COUNT;
                 column++) {
                Cell cell = new Cell(row, column);
                cell.setCellType(CellType.EMPTY);
                cells[row][column] = cell;
            }
        }
    }

    public Cell[][] getCells() {
        return cells;
    }

    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }

    public void generateFoodPos() {
        int row = 0, col = 0;
        do {
            row = (int)(Math.random() * ROW_COUNT);
            col = (int)(Math.random() * COL_COUNT);
        } while (cells[row][col].getCellType() == CellType.SNAKE);
        cells[row][col].setCellType(CellType.FOOD);
    }
}
