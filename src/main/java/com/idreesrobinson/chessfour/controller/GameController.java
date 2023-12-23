package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.view.ChessBoard;
import com.idreesrobinson.chessfour.view.Square;
import javafx.event.EventHandler;
import javafx.event.EventTarget;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class GameController {

    private static String currentPlayerColour;
    private static ChessBoard cb;
    private String gameState = "Inactive";
    private Piece clickedPiece;

    public GameController(GridPane chessBoard) {
        cb = new ChessBoard(chessBoard);
        clickedPiece = null;
        currentPlayerColour = "white";
        this.gameState = "Active";
        addEventHandlers(cb.chessBoard);
    }

    private void addEventHandlers(GridPane chessBoard) {
        chessBoard.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                EventTarget target = event.getTarget();

                ViewController.deselectPiece(clickedPiece);

                switch (target) {
                    case Piece p -> {
                        clickedPiece = p;
                        ViewController.processClickedPiece(clickedPiece, currentPlayerColour, gameState);
                    }
                    case Square s -> {

                        // return if clicked on square without a piece
                        if (!s.isPiecePlaced()) {
                            return;
                        }

                        clickedPiece = (Piece) s.getChildren().get(0);
                        ViewController.processClickedPiece(clickedPiece, currentPlayerColour, gameState);
                    }
                    default -> System.out.println("Clicked on " + target.getClass());
                }


            }
        });
    }
}
