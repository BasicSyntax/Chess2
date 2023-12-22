package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.model.gamemodels.Piece;
import com.idreesrobinson.chessfour.view.ChessBoard;
import com.idreesrobinson.chessfour.view.Square;
import javafx.event.EventHandler;
import javafx.event.EventTarget;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class Game {

    private static String currentPlayerColour;
    private static ChessBoard cb;
    private String gameState = "Inactive";
    private Piece clickedPiece;

    public Game(GridPane chessBoard) {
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

                switch (target) {
                    case Piece p -> {
                        System.out.println("Clicked a Piece");
                        clickedPiece = p;
                        // return if clicked piece is not the players colour
                        if (!(clickedPiece.getColour().equals(currentPlayerColour))) {
                            deselectPiece();
                            System.out.print(" ..that is not of the players colour");
                            return;
                        }

                        // return if game is not active
                        if (!gameState.equals("Active")) {
                            deselectPiece();
                            System.out.print(" ..but the game is not active");
                            return;
                        }

                        DropShadow borderGlow = new DropShadow();
                        borderGlow.setColor(Color.BLACK);
                        borderGlow.setOffsetX(0f);
                        borderGlow.setOffsetY(0f);
                        clickedPiece.setEffect(borderGlow);

                        clickedPiece.showPossibleMoves(true);
                    }
                    case Square s -> {
                        System.out.println("Clicked a Square");

                        // return if clicked on square without a piece
                        if (!s.isPiecePlaced()) {
                            deselectPiece();
                            System.out.print(" ..but it has no piece on it");
                            return;
                        }
                        clickedPiece = (Piece) s.getChildren().get(0);

                        // return if clicked piece is not the players colour
                        if (!(clickedPiece.getColour().equals(currentPlayerColour))) {
                            deselectPiece();
                            System.out.print(" ..that has a piece but it is not of the players colour");
                            return;
                        }

                        // return if game is not active
                        if (!gameState.equals("Active")) {
                            deselectPiece();
                            System.out.print(" ..but the game is not active");
                            return;
                        }

                        DropShadow borderGlow = new DropShadow();
                        borderGlow.setColor(Color.BLACK);
                        borderGlow.setOffsetX(0f);
                        borderGlow.setOffsetY(0f);
                        clickedPiece.setEffect(borderGlow);

                        clickedPiece.showPossibleMoves(true);

                    }
                    default -> System.out.println("Clicked on " + target.getClass());
                }


            }
        });
    }

    private void selectPiece(boolean game) {
        // highlight
        // show moving options
    }

    private void deselectPiece() {
        if (clickedPiece == null) return;
        clickedPiece.setEffect(null);
        clickedPiece.showPossibleMoves(false);
        clickedPiece = null;
    }

    private void movePiece(Square square) {
    }

    private void takePiece(Square square) {
    }
}
