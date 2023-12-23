package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.view.GameEffects;
import com.idreesrobinson.chessfour.view.Square;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

public class ViewController {

    @FXML
    GridPane chessBoard;

    public static void highlightSquare(String square) {
    }

    public void initialize(){

        GameController game = new GameController(chessBoard);

    }

    public static void processClickedPiece(Piece clickedPiece, String currentPlayerColour, String gameState) {

        // return if clicked piece is not the players colour
        if (!(clickedPiece.getColour().equals(currentPlayerColour))) {
            System.out.println("  ..that is not of the players colour");
            return;
        }

        // return if game is not active
        if (!gameState.equals("Active")) {
            System.out.println("  ..but the game is not active");
            return;
        }

        GameEffects.highlightClickedPiece(clickedPiece);

        clickedPiece.showPossibleMoves(true);
    }

    public static void selectPiece(boolean game, Piece clickedPiece) {
        // highlight
        // show moving options
    }

    public static void deselectPiece(Piece clickedPiece) {
        if (clickedPiece == null) return;
        clickedPiece.setEffect(null);
        clickedPiece.showPossibleMoves(false);
        clickedPiece = null;
    }

    public static void movePiece(Square square, Piece clickedPiece) {
    }

    public static void takePiece(Square square, Piece clickedPiece) {
    }
}
