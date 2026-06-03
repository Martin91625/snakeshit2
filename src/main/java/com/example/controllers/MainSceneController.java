/*
* File: MainSceneController.java
* Author: El Miri Martin
* Copyright: 2026, El Miri Martin
* Group: Szoft I/N
* Date: 2026-06-03
* Github: https://github.com/Martin91625/
* Licenc: MIT
*/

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
