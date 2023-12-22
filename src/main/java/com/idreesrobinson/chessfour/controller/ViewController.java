package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.Game;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

public class ViewController {

    @FXML
    GridPane chessBoard;

    public void initialize(){

        Game game = new Game(chessBoard);

    }
}
