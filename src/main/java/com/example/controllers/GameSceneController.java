package com.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

public class GameSceneController {

    @FXML
    private Canvas gameCanvas;

    private final Stage gameRootStage = com.example.App._stage;
    private final Scene gameRootScene = com.example.App._scene;

    public void initialize() {
        GraphicsContext gc = gameCanvas.getGraphicsContext2D();
    }
}
