package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.ChessBoard;

import java.util.Objects;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class ChessUtil {
    private static short isEnPassantPossibleForNextMove = 0;
    private static Square whichSquareMayMakeEnPassant;

    public static String convertToChessCoordinates(int x, int y) {
        return String.valueOf((char) (104 - x)) + (y + 1);
    }

    public static void flagNextForEnPassant(Square sq) {
        System.out.println(sq + " flagged for en passant");
        isEnPassantPossibleForNextMove = 2;
        whichSquareMayMakeEnPassant = sq;
    }

    public static boolean isEnPassantPossible() {
        return isEnPassantPossibleForNextMove == 1;
    }

    public static void endOfTurn() {
        if (isEnPassantPossibleForNextMove > 1) {
            --isEnPassantPossibleForNextMove;
        } else if (isEnPassantPossibleForNextMove == 1) {
            --isEnPassantPossibleForNextMove;
            System.out.println("Removing held position for en passant at : " + whichSquareMayMakeEnPassant);
            whichSquareMayMakeEnPassant = null;
        }
    }

    public static Square getEnPassantSquare() {
        return whichSquareMayMakeEnPassant;
    }

    public static void isCastleAvailable() {

    }

    public static void isKingChecked() {

    }

    public static void isKingCheckmated() {

    }

    public static boolean canPieceTakeAnotherInEnPassant(Piece movingPiece, Square clickedSquare) {

        //System.out.println("Checking if en passant possible");
        // Previous turn had an en passantable move
        if (!ChessUtil.isEnPassantPossible()) {
//            System.out.println("NO EP: Previous move was not double pawn move");
            return false;
        }

        // Moving Piece is in either the 4th rank (as black) or the 5th rank (as white)
        if (!(movingPiece.getYCoord() == 3 && Objects.equals(movingPiece.getColour(), "black"))
                && !(movingPiece.getYCoord() == 4 && Objects.equals(movingPiece.getColour(), "white"))) {
//            System.out.println("NO EP: Moving piece not on the right rank: "
//                    + movingPiece.getXCoord() + ", "
//                    + movingPiece.getYCoord());
            return false;
        }


        // Square to be attacked does not have a piece on it
        if (clickedSquare.getChildren().stream().findFirst().isPresent()) {
//            System.out.println("NO EP: Attacked square has no piece");
            return false;
        }

        // Square is en passant-able square
        if (!(ChessUtil.getEnPassantSquare() == clickedSquare)) {
//            System.out.println("NO EP: Square is not en passant-able");
            return false;
        }
        var adjacentSquareLeft = ChessBoard.getSquare(generateSquareNameFromCoordinates(movingPiece.getXCoord() - 1, movingPiece.getYCoord()));
        var adjacentSquareRight = ChessBoard.getSquare(generateSquareNameFromCoordinates(movingPiece.getXCoord() + 1, movingPiece.getYCoord()));
        var adjacentSquareDiagLeft = movingPiece.getColour().equals("black") ?
                ChessBoard.getSquare(generateSquareNameFromCoordinates(movingPiece.getXCoord() - 1, movingPiece.getYCoord() - 1)) :
                ChessBoard.getSquare(generateSquareNameFromCoordinates(movingPiece.getXCoord() - 1, movingPiece.getYCoord() + 1));
        var adjacentSquareDiagRight = movingPiece.getColour().equals("black") ?
                ChessBoard.getSquare(generateSquareNameFromCoordinates(movingPiece.getXCoord() + 1, movingPiece.getYCoord() - 1)) :
                ChessBoard.getSquare(generateSquareNameFromCoordinates(movingPiece.getXCoord() + 1, movingPiece.getYCoord() + 1));


        // Square to be attacked is diagonally left or right forward of moving piece
        if (clickedSquare == adjacentSquareDiagLeft) {

            // Square directly adjacent (left or right depending on sq clicked has pawn on it
            var checkIfPieceIsPresentSqLeft = adjacentSquareLeft.getChildren().stream().findFirst();
            if (checkIfPieceIsPresentSqLeft.isPresent()) {
                return true;
            }
        } else if (clickedSquare == adjacentSquareDiagRight) {


            // Square directly adjacent (left or right depending on sq clicked has pawn on it
            var checkIfPieceIsPresentSqRight = adjacentSquareRight.getChildren().stream().findFirst();
            if (checkIfPieceIsPresentSqRight.isPresent()) {
                return true;
            }
        }

        System.out.println("NO EP: dno why ....");
        return false;
    }

    public static boolean confirmPawnMoveAllowsEnPassant(Piece movingPiece, Square newSquare) {

        // System.out.println("Checking pawn move from " + movingPiece.getYCoord() + " to " + newSquare.getY());
        // confirm pawn moves 2 spaces off starting square
        return (movingPiece.getColour().equals("black")
                && movingPiece.getYCoord() == 6
                && newSquare.getY() == 4)
                ||
                (movingPiece.getColour().equals("white")
                        && movingPiece.getYCoord() == 1
                        && newSquare.getY() == 3);

    }
}
