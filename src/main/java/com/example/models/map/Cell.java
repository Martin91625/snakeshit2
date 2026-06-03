/*
* File: Cell.java
* Author: El Miri Martin
* Copyright: 2026, El Miri Martin
* Group: Szoft I/N
* Date: 2026-06-03
* Github: https://github.com/Martin91625/
* Licenc: MIT
*/

package com.example.models.map;

public class Cell {

    private final int row, col;
    private CellType cellType;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public CellType getCellType() {
        return cellType;
    }

    public void setCellType(CellType cellType) {
        this.cellType = cellType;
    }
}
