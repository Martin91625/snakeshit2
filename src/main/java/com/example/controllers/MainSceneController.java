package com.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainSceneController {

    @FXML
    private Button exitGameButton;

    @FXML
    private Button playGameButton;

    @FXML
    public void initialize() {
        initEvent();
    }

    private void initEvent() {
        exitGameButton.setOnAction(e -> onClickExitGame());
        playGameButton.setOnAction(e -> onClickPlayGame());
    }

    private void onClickExitGame() {
        System.exit(0);
    }

    private void onClickPlayGame() {
        com.example.App.setRoot("gameScene");        
    }
}
