package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.view.ChessBoard;
import com.idreesrobinson.chessfour.view.GameEffects;
import com.idreesrobinson.chessfour.view.Square;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

import java.util.List;

public class ViewController {

    @FXML
    GridPane chessBoard;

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
        if (clickedPiece.getType().equals("Pawn")) {
            GameEffects.highlightClickedPiece(clickedPiece);
            highlightMoveableSquares(clickedPiece);
        }
    }

    public static void highlightMoveableSquares(Piece clickedPiece) {
        // highlight
        var possibleMoves = clickedPiece.getPossibleMoves();
        System.out.println("Pawn " + clickedPiece.getName() + " has possible moves : " + possibleMoves);
        for (var pm : possibleMoves) {
            System.out.println(pm);
            GameEffects.highlightSquare(ChessBoard.getSquare(pm));
        }
        // show moving options

        // show attacking options

        // show defending options
    }

    public static void deselectPiece(Piece clickedPiece) {
        if (clickedPiece != null
                && clickedPiece.getType().equals("Pawn")) {
            GameEffects.unhighlightClickedPiece(clickedPiece);
            clickedPiece = null;
        }
    }

    public static void movePiece(Square square, Piece clickedPiece) {
    }

    public static void takePiece(Square square, Piece clickedPiece) {
    }

    public void initialize() {

        GameController game = new GameController(chessBoard);

    }
}
