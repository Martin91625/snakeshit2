/*
* File: GameSceneController.java
* Author: El Miri Martin
* Copyright: 2026, El Miri Martin
* Group: Szoft I/N
* Date: 2026-06-03
* Github: https://github.com/Martin91625/
* Licenc: MIT
*/

package com.example.controllers;

import com.example.models.map.Cell;
import com.example.models.map.CellType;
import com.example.models.map.GameInstance;
import com.example.models.map.SnakeDirection;
import com.example.models.map.SnakeMap;
import com.example.models.snake.Snake;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GameSceneController {

    @FXML
    private Canvas gameCanvas;
    private GraphicsContext gc;
    private final Color[] foodColors = {Color.PURPLE, Color.GREEN, Color.RED, Color.BLUE, Color.YELLOW};

    private final Stage gameRootStage = com.example.App._stage;
    private final Scene gameRootScene = com.example.App._scene;

    AnimationTimer at;
    double dt;
    double acc;
    final double td = 0.5;

    int squareSize = 30;
    int rowCount = 20;
    int colCount = 20;
    int foodColorIndex = 0;
    Cell initPos = new Cell(0, 0);
    Snake snake = new Snake(initPos);
    SnakeMap map = new SnakeMap(rowCount, colCount);
    GameInstance game = new GameInstance(snake, map);

    

    public void initialize() {
        gameRootStage.setWidth(colCount  * squareSize);
        gameRootStage.setHeight((rowCount + 1) * squareSize);
        gameCanvas.setWidth(colCount * squareSize);
        gameCanvas.setHeight(rowCount * squareSize);

        gc = gameCanvas.getGraphicsContext2D();
        game.setGameOver(false);
        game.setFoodIsEaten(false);
        game.setDirection(SnakeDirection.DIRECTION_RIGHT);
        game.setNextDirection(SnakeDirection.DIRECTION_RIGHT);
        map.generateFoodPos();
        initEvent();
        initGameLoop();
    }

    private void initEvent() {
        gameRootScene.setOnKeyPressed(e -> {
            SnakeDirection direction = game.getDirection();
            KeyCode key = e.getCode();
            if((key == KeyCode.UP || key == KeyCode.W)  && direction != SnakeDirection.DIRECTION_DOWN) 
                game.setNextDirection(SnakeDirection.DIRECTION_UP);
            else if((key == KeyCode.DOWN || key == KeyCode.S) && direction != SnakeDirection.DIRECTION_UP)
                game.setNextDirection(SnakeDirection.DIRECTION_DOWN);
            else if((key == KeyCode.LEFT || key == KeyCode.A) && direction != SnakeDirection.DIRECTION_LEFT)
                game.setNextDirection(SnakeDirection.DIRECTION_LEFT);
            else if((key == KeyCode.RIGHT || key == KeyCode.D) && direction != SnakeDirection.DIRECTION_RIGHT)
                game.setNextDirection(SnakeDirection.DIRECTION_RIGHT);
        });
    }

    private void initGameLoop() {
        at = new AnimationTimer() {
            long lastTime = 0;

            @Override
            public void handle(long now) {
                if(lastTime == 0) {
                    lastTime = now;
                    return;
                }
                dt = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                acc += dt;

                while(acc >= td) {
                    game.update();
                    acc -= td;
                }
                render();
            }
        }; at.start();
    }

    private void render() {
        clearCanvas();
        drawObjects();
    }

    private void clearCanvas() {
        gc.setFill(Color.GREY);
        gc.fillRect(0, 0, rowCount * squareSize, colCount * squareSize);
    }

    private void drawObjects() {
        int snakeNodeNum = snake.getSnakeBodyCells().size();
        int foodNum = 1;
        if(game.foodIsEaten) {
            foodColorIndex = (int)(Math.random() * foodColors.length);
            game.foodIsEaten = false;
        }

        for (int row = 0; row < rowCount; row++) {

            for (int col = 0; col < colCount; col++) {

                if(map.getCells()[row][col].getCellType() == CellType.SNAKE && snakeNodeNum > 0) {

                    gc.setFill(Color.LIME);
                    gc.fillRect(row * squareSize, col * squareSize, squareSize, squareSize);
                    snakeNodeNum--;
                }

                if(map.getCells()[row][col].getCellType() == CellType.FOOD && foodNum > 0) {

                    gc.setFill(foodColors[foodColorIndex]);
                    gc.fillRect(row * squareSize, col * squareSize, squareSize, squareSize);
                    foodNum--;
                }

                if(snakeNodeNum == 0 && foodNum == 0) {
                    return;
                }
            }
        }
    }
}
