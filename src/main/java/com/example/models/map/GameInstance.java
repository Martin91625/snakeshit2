package com.example.models.map;

import com.example.models.snake.Snake;

public class GameInstance {
    
    public static final int 
        DIRECTION_RIGHT = 1,
        DIRECTION_LEFT = -1,
        DIRECTION_UP = 2,
        DIRECTION_DOWN = -2;

    private Snake snake;
    private SnakeMap snakeMap;
    private int direction;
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
    public int getDirection() {
        return direction;
    }
    public void setDirection(int direction) {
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
            case DIRECTION_RIGHT -> col++;
            case DIRECTION_LEFT -> col--;
            case DIRECTION_UP -> row--;
            case DIRECTION_DOWN -> row++;    
            default -> {}
        }
        Cell nextCell = snakeMap.getCells()[row][col];
        return nextCell;
    }

    public void update() {
        if(!gameOver) {
            Cell nextCell = getNextCell(snake.getHead());
            if(snake.checkCrash(nextCell)) {
                gameOver = true;
            } else {
                snake.move(nextCell);
                if(nextCell.getCellType().equals(CellType.FOOD)) {
                    snake.grow();
                    snakeMap.generateFoodPos();
                }
            }
        }
    }
}
