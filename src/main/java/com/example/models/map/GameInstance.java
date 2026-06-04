/*
* File: GameInstance.java
* Author: El Miri Martin
* Copyright: 2026, El Miri Martin
* Group: Szoft I/N
* Date: 2026-06-03
* Github: https://github.com/Martin91625/
* Licenc: MIT
*/

package com.example.models.map;

import com.example.models.snake.Snake;

public class GameInstance {
    
    private Snake snake;
    private SnakeMap snakeMap;
    private SnakeDirection direction;
    private SnakeDirection nextDirection;
    private boolean gameOver;
    public boolean foodIsEaten;

    public GameInstance(Snake snake, SnakeMap snakeMap) {
        this.snake = snake;
        this.snakeMap = snakeMap;
    }

    public Snake getSnake() {
        return snake;
    }
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    public SnakeMap getMap() {
        return snakeMap;
    }
    public void setMap(SnakeMap map) {
        this.snakeMap = map;
    }
    public SnakeDirection getDirection() {
        return direction;
    }
    public void setDirection(SnakeDirection direction) {
        this.direction = direction;
    }
    public void setNextDirection(SnakeDirection nextDirection) {
        this.nextDirection = nextDirection;
    }
    public boolean isGameOver() {
        return gameOver;
    }
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isFoodIsEaten() {
        return foodIsEaten;
    }

    public void setFoodIsEaten(boolean foodIsEaten) {
        this.foodIsEaten = foodIsEaten;
    }

    private Cell getNextCell(Cell currentPos) {
        
        int row = currentPos.getRow();
        int col = currentPos.getCol();
        switch (direction) {
            case DIRECTION_RIGHT -> row++;
            case DIRECTION_LEFT -> row--;
            case DIRECTION_UP -> col--;
            case DIRECTION_DOWN -> col++;    
            default -> {}
        }
        try {
            Cell nextCell = snakeMap.getCells()[row][col];  
            return nextCell;  
        } catch (ArrayIndexOutOfBoundsException e) {
            return currentPos;
        }
    }

     public void applyNextDirection() {
        if (
            (direction.equals(SnakeDirection.DIRECTION_UP) && nextDirection.equals(SnakeDirection.DIRECTION_DOWN)) ||
            (direction.equals(SnakeDirection.DIRECTION_DOWN) && nextDirection.equals(SnakeDirection.DIRECTION_UP)) ||
            (direction.equals(SnakeDirection.DIRECTION_LEFT) && nextDirection.equals(SnakeDirection.DIRECTION_RIGHT)) ||
            (direction.equals(SnakeDirection.DIRECTION_RIGHT) && nextDirection.equals(SnakeDirection.DIRECTION_LEFT))
        ) {
            return;
        }
        direction = nextDirection;
    }

    public void update() {
        applyNextDirection();
        if(!gameOver) {
            Cell nextCell = getNextCell(snake.getHead());
            if(snake.checkCrash(nextCell)) {
                gameOver = true;
            } else {
                if(nextCell.getCellType() == CellType.FOOD) {
                    foodIsEaten = true;
                    snake.grow();
                    snakeMap.generateFoodPos();
                }
                snake.move(nextCell);
            }
        }
    }
}
