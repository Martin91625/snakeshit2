/*
* File: Snake.java
* Author: El Miri Martin
* Copyright: 2026, El Miri Martin
* Group: Szoft I/N
* Date: 2026-06-03
* Github: https://github.com/Martin91625/
* Licenc: MIT
*/

package com.example.models.snake;

import java.util.LinkedList;

import com.example.models.map.Cell;
import com.example.models.map.CellType;

public class Snake {
    
    private LinkedList<Cell> snakeBodyCells = new LinkedList<>();
    private Cell head;

    public Snake(Cell initPos) {
        head = initPos;
        snakeBodyCells.add(head);
        head.setCellType(CellType.SNAKE);
    }

    public void grow() {snakeBodyCells.add(1, head);}

    public void move(Cell nextCell) {
        Cell tail = snakeBodyCells.removeLast();
        tail.setCellType(CellType.EMPTY);
        head = nextCell;
        head.setCellType(CellType.SNAKE);
        snakeBodyCells.addFirst(head);
    }

    public boolean checkCrash(Cell nextCell) {
        for (Cell cell : snakeBodyCells) {
            if(cell == nextCell) {
                System.out.println("GAME OVER!");
                return true;
            }
        }
        return false;
    }

    public LinkedList<Cell> getSnakeBodyCells() {
        return snakeBodyCells;
    }

    public void setSnakeBodyCells(LinkedList<Cell> snakeBodyCells) {
        this.snakeBodyCells = snakeBodyCells;
    }

    public Cell getHead() {
        return head;
    }

    public void setHead(Cell head) {
        this.head = head;
    }
}
