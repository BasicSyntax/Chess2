package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.view.ChessBoard;
import com.idreesrobinson.chessfour.view.GameEffects;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

public class ViewController {

    @FXML
    GridPane chessBoard;

    // if click is on a location of a potential move
    // -> check game state considering if move is legal
    // -> move piece
    // otherwise deselect piece

    public static void processClickedPiece(Piece previouslyClickedPiece
            , Piece clickedPiece
            , String gameState) {
        // return if game is not active
        if (!gameState.equals("Active")) {
            System.out.println("The game has concluded, nothing to continue");
            return;
        }
        if (clickedPiece.getType().equals("Pawn")) {
            GameEffects.highlightClickedPiece(clickedPiece);
            highlightMoveableSquares(clickedPiece);
        }
    }

    public static void highlightMoveableSquares(Piece clickedPiece) {
        var possibleMoves = clickedPiece.getPossibleMoves();
        System.out.println(clickedPiece.getName() + " has possible moves : " + possibleMoves);
        if (possibleMoves != null) {
            for (var pm : possibleMoves) {
                var sq = ChessBoard.getSquare(pm);
                if (!sq.isPiecePlaced()) {
                    GameEffects.highlightSquareMovement(sq);
                } else if(sq.isPiecePlaced()){
                    // BUG : may not have children causing IOOB
                    Piece piece = (Piece) sq.getChildren().get(0);
                    if (piece.getColour().equals(clickedPiece.getColour())) {
                        GameEffects.highlightSquareDefend(sq);
                    } else {
                        GameEffects.highlightSquareAttack(sq);
                    }
                }
            }
        }
        // show moving options

        // show attacking options

        // show defending options
    }

    public static void deselectPiece(Piece clickedPiece) {
        if (clickedPiece != null
                && clickedPiece.getType().equals("Pawn")) {
            GameEffects.unhighlightClickedPiece(clickedPiece);
        }
    }

    public void initialize() {

        GameController game = new GameController(chessBoard);

    }
}
