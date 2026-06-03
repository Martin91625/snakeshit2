package com.example.models.map;

import com.example.models.snake.Snake;

public class GameInstance {
    
    private Snake snake;
    private SnakeMap snakeMap;
    private SnakeDirection direction;
    private boolean gameOver;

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
    public boolean isGameOver() {
        return gameOver;
    }
    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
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

    public void update() {
        if(!gameOver) {
            Cell nextCell = getNextCell(snake.getHead());
            if(snake.checkCrash(nextCell)) {
                gameOver = true;
            } else {
                if(nextCell.getCellType() == CellType.FOOD) {
                    System.out.println("KAJA");
                    snake.grow();
                    snakeMap.generateFoodPos();
                }
                snake.move(nextCell);
            }
        }
    }
}
