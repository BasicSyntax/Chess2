package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.ChessUtil;
import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.model.Square;
import com.idreesrobinson.chessfour.view.ChessBoard;
import javafx.event.EventHandler;
import javafx.event.EventTarget;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class GameController {

    private static String currentPlayerColour;
    private static ChessBoard cb;
    private static Piece previouslyClickedPiece;
    private static Piece clickedPiece;
    private String gameState = "Inactive";

    public GameController(GridPane chessBoard) {
        cb = new ChessBoard(chessBoard);
        clickedPiece = null;
        previouslyClickedPiece = null;
        currentPlayerColour = "white";
        this.gameState = "Active";
        addEventHandlers(cb.chessBoard);
    }

    private static void movePiece(Piece movingPiece, Square newSquare) {
        Square previousSquare;

        // if en passant may be possible
        if (movingPiece.getType().equals("Pawn") && ChessUtil.isEnPassantPossible()) {

            // only process en passant if the attacking piece is adjacent to the opponents pawn

            //get Y coord from square
            var yCoordinate = movingPiece.getYCoord();
            //get X coord from moving piece
            var xCoordinate = newSquare.getY();
            if ((xCoordinate == 2
                            && currentPlayerColour.equals("Black"))
                            || (xCoordinate == 7
                            && currentPlayerColour.equals("White"))) {

                var adjacentSquare = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordinate, yCoordinate));

                var checkIfPieceIsPresent = adjacentSquare.getChildren().stream().findFirst();

                checkIfPieceIsPresent.ifPresent(p -> {
                    System.out.println("Taking piece "
                            + p
                            + " with "
                            + movingPiece
                            + " with en passant");
                });
                adjacentSquare.removePiece();
            } else {

                // normal circumstances
                System.out.println("Moving piece "
                        + movingPiece
                        + " to "
                        + newSquare);
                previousSquare = (Square) movingPiece.getParent();

            }
            previousSquare = (Square) movingPiece.getParent();
        } else {

            // normal circumstances
            System.out.println("Moving piece "
                    + movingPiece
                    + " to "
                    + newSquare);
            previousSquare = (Square) movingPiece.getParent();
        }
        previousSquare.removePiece();
        newSquare.addPiece(movingPiece);
        changePlayer();
    }

    private static boolean takePiece(Piece attackingPiece, Piece pieceBeingTaken) {
        if (pieceBeingTaken.getType().equals("King")) {
            System.out.println("ILLEGAL MOVE : cannot take a king ....how did you get to this position? please report his as a bug at basicsyntax.co.uk/OpenChess/Bugs !");
            return false;
        }
        System.out.println("Taking piece "
                + pieceBeingTaken
                + " with "
                + attackingPiece
                + " on "
                + pieceBeingTaken.getLocation());
        Square previousSquare = (Square) attackingPiece.getParent();
        Square newSquare = (Square) pieceBeingTaken.getParent();

        previousSquare.removePiece();
        newSquare.removePiece();
        newSquare.addPiece(attackingPiece);
        changePlayer();
        return true;
    }

    public static void resetClick() {
        clickedPiece = null;
        previouslyClickedPiece = null;
    }

    public static void changePlayer() {
        if (currentPlayerColour.equals("black")) currentPlayerColour = "white";
        else currentPlayerColour = "black";
        System.out.println(currentPlayerColour + "'s turn to move");
    }

    private void addEventHandlers(GridPane chessBoard) {
        chessBoard.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                EventTarget target = event.getTarget();

                //click

                // if click is on a location of a potential move
                // -> check game state considering if move is legal
                // -> move piece
                // otherwise deselect piece
                previouslyClickedPiece = clickedPiece;
                ViewController.deselectPiece(previouslyClickedPiece);


                switch (target) {
                    case Piece p -> {
                        clickedPiece = p;
                        processPieceBeingClicked();
                    }

                    case Square s -> {

                        // return if clicked on square without a piece
                        if (s.isOccupiedByPiece()) {
                            var checkIfPieceIsPresent = s.getChildren().stream().findFirst();
                            checkIfPieceIsPresent.ifPresent(node -> {
                                clickedPiece = (Piece) node;
                                processPieceBeingClicked();
                            });
                        } else {

                            // if legal move then move piece to square
                            if (previouslyClickedPiece != null) {
                                for (var sq : previouslyClickedPiece.getPossibleMoves()) {
                                    if (sq.equals(s.getName())) {
                                        movePiece(previouslyClickedPiece, s);
                                    }
                                }
                            }
                            // action occurred, reset clicks
                            ViewController.deselectPiece(clickedPiece);
                            ChessUtil.endOfTurn();
                            resetClick();
                        }
                    }
                    default -> System.out.println("Clicked on " + target.getClass());
                }


            }

            private void processPieceBeingClicked() {
                if (clickedPiece != null
                        && clickedPiece.getColour().equals(currentPlayerColour)) {
                    ViewController.processClickedPiece(previouslyClickedPiece, clickedPiece, gameState);
                    return;
                    // clicked on opponents pieces
                } else if (previouslyClickedPiece != null
                        && previouslyClickedPiece.getColour().equals(currentPlayerColour)) {
                    for (var sq : previouslyClickedPiece.getPossibleMoves()) {
                        if (sq.equals(clickedPiece.getLocation())) {
                            if (takePiece(previouslyClickedPiece, clickedPiece)) {
                                System.out.println(currentPlayerColour
                                        + " takes piece "
                                        + clickedPiece.getName()
                                        + " with "
                                        + previouslyClickedPiece.getName()
                                        + ", Algebraic notation : "
                                        + previouslyClickedPiece.getNotation()
                                        + "x"
                                        + clickedPiece.getLocation());
                            } else {
                                System.out.println(currentPlayerColour
                                        + " cannot take piece "
                                        + clickedPiece.getName()
                                        + " with "
                                        + previouslyClickedPiece.getName());
                                System.out.println("There may be multiple reasons why this cannot happen... check, checkmate, pinned piece, attempting to take a king");
                                return;
                            }
                        }
                    }
                }
                ViewController.deselectPiece(clickedPiece);
                resetClick();
            }
        });
    }
}
