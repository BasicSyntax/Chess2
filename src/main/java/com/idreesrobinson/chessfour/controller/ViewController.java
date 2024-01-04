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
        var pieceName = clickedPiece.getType();
//        if (pieceName.equals("Pawn")
//                || pieceName.equals("Knight")
//                || pieceName.equals("Rook")
//        ) {
            GameEffects.highlightClickedPiece(clickedPiece);
            highlightMoveableSquares(clickedPiece);
//        }
    }

    public static void highlightMoveableSquares(Piece clickedPiece) {
        var possibleMoves = clickedPiece.getPossibleMoves();
        System.out.println(clickedPiece.getName() + " has possible moves : " + possibleMoves);
        if (possibleMoves != null) {
            for (var pm : possibleMoves) {
                var sq = ChessBoard.getSquare(pm);

                if(sq == null){continue;}

                if(sq.isOccupiedByPiece()) {
                    // BUG : may not have children causing IOOB
                    // the isOccupiedByPiece is being modified somehow after some Knight moves
                    var checkIfPieceIsPresent = sq.getChildren().stream().findFirst();
                    checkIfPieceIsPresent.ifPresent(p -> {
                        Piece piece = (Piece) p;
                        if (piece.getColour().equals(clickedPiece.getColour())) {
                            GameEffects.highlightSquareDefend(sq);
                        } else {
                            GameEffects.highlightSquareAttack(sq);
                        }
                    });
                } else {
                    GameEffects.highlightSquareMovement(sq);
                }
            }
        }
        // show moving options

        // show attacking options

        // show defending options
    }

    public static void deselectPiece(Piece clickedPiece) {
        if (clickedPiece == null) {
            return;
        }
        var pieceName = clickedPiece.getType();
//        if (pieceName.equals("Pawn")
//                || pieceName.equals("Knight")
//                || pieceName.equals("Rook")
//        ) {
            GameEffects.unhighlightClickedPiece(clickedPiece);
//        }
    }

    public void initialize() {

        GameController game = new GameController(chessBoard);

    }
}
