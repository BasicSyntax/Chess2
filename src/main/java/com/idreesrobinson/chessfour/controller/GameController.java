package com.idreesrobinson.chessfour.controller;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.model.Square;
import com.idreesrobinson.chessfour.view.ChessBoard;
import javafx.event.EventHandler;
import javafx.event.EventTarget;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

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

    private static void movePiece(Piece previouslyClickedPiece, Square newSquare) {
        System.out.println("Moving piece "
                + previouslyClickedPiece
                + " to "
                + newSquare);
        Square previousSquare = (Square) previouslyClickedPiece.getParent();

        newSquare.addPiece(previouslyClickedPiece);
        //previousSquare.removePiece();
        changePlayer();
    }

    private static void takePiece(Piece attackingPiece, Piece pieceBeingTaken) {
        if(pieceBeingTaken.getType().equals("King")){
            System.out.println("ILLEGAL MOVE : cannot take a king ....how did you get to this position? please report his as a bug at basicsyntax.co.uk/OpenChess/Bugs !");
            return;
        }
        System.out.println("Taking piece "
                + pieceBeingTaken
                + " with "
                + attackingPiece
                + " on "
                + pieceBeingTaken.getLocation());
        Square previousSquare = (Square) attackingPiece.getParent();
        Square newSquare = (Square) pieceBeingTaken.getParent();

        newSquare.removePiece();
        newSquare.addPiece(attackingPiece);
        //previousSquare.removePiece();
        changePlayer();
    }

    public static void resetClick() {
        clickedPiece = null;
        previouslyClickedPiece = null;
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
                        if (clickedPiece.getColour().equals(currentPlayerColour))
                            ViewController.processClickedPiece(previouslyClickedPiece, clickedPiece, gameState);
                        else {
                            if (previouslyClickedPiece != null) {
                                for (var sq : previouslyClickedPiece.getPossibleMoves())
                                    if (sq.equals(clickedPiece.getLocation())) {
                                        System.out.println("Taking piece "
                                                + clickedPiece.getName()
                                                + " with "
                                                + previouslyClickedPiece.getName());
                                        takePiece(previouslyClickedPiece, clickedPiece);
                                        break;
                                    }
                            }
                            ViewController.deselectPiece(clickedPiece);
                            resetClick();
                        }
                    }
                    case Square s -> {

                        // return if clicked on square without a piece
                        if (!s.isPiecePlaced()) {

                            // if legal move then move piece to square
                            if (previouslyClickedPiece != null) {
                                for (var sq : previouslyClickedPiece.getPossibleMoves()) {
                                    System.out.println("Checking if " + sq + " is on the same square as " + s.getName());
                                    if (sq.equals(s.getName())) {
                                        movePiece(previouslyClickedPiece, s);
                                        break;
                                    }
                                }
                            }
                            // action occurred, reset clicks
                            ViewController.deselectPiece(clickedPiece);
                            resetClick();
                        } else if (s.isPiecePlaced()){
                            // clicked on a square with a piece
                            // BUG : may not have children causing IOOB
                            clickedPiece = (Piece) s.getChildren().get(0);
                            if (clickedPiece.getColour().equals(currentPlayerColour))
                                ViewController.processClickedPiece(previouslyClickedPiece, clickedPiece, gameState);
                        }
                    }
                    default -> System.out.println("Clicked on " + target.getClass());
                }


            }
        });
    }

    public static void changePlayer(){
        if(currentPlayerColour.equals("black")) currentPlayerColour = "white";
        else currentPlayerColour = "black";
        System.out.println(currentPlayerColour + "'s turn to move");
    }
}
