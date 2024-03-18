package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.ChessBoard;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class Pawn extends Piece {

    public Pawn(String colour, int posX, int posY) {
        super(colour, posX, posY, "Pawn");
        setImage();
    }

    @Override
    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();
        if (Objects.equals(this.colour, "white")) {

            while (getXCoord() >= 1 && getXCoord() <= 8 && getYCoord() >= 1 && getYCoord() <= 8) {
                // is pawn on starting pos? then check two moves ahead
                int xCoordForward = (int) (getXCoord());
                int yCoordForward = (int) (getYCoord() + 1);
                int yCoordForwardStartingLeap = (int) (getYCoord() + 2);
                int xCoordForwardLeft = (int) (getXCoord() - 1);
                int yCoordForwardLeft = (int) (getYCoord() + 1);
                int xCoordForwardRight = (int) (getXCoord() + 1);
                int yCoordForwardRight = (int) (getYCoord() + 1);

                // if no piece is placed one space ahead
                var sqOneInFront = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForward, yCoordForward));


                if (sqOneInFront != null && !sqOneInFront.isOccupiedByPiece()) {
                    //System.out.println("Potential move pawn one space forward has space to move");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForward, yCoordForward));
                } else {
                    //System.out.println("Potential move cannot be done - piece on square one space forward");
                }

                // if piece is on row 1 and no piece is placed two spaces ahead
                var sqTwoSpacesInFront = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForward, yCoordForwardStartingLeap));
                if (getYCoord() == 1
                        && sqOneInFront != null
                        && !sqOneInFront.isOccupiedByPiece()
                        && sqTwoSpacesInFront != null
                        && !sqTwoSpacesInFront.isOccupiedByPiece()) {
                    //System.out.println("Potential move pawn to two spaces ahead has space to move");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForward, yCoordForwardStartingLeap));
                    // ChessUtil.flagNextForEnPassant(sqTwoSpacesInFront, sqOneInFront); // should only flag if this move is made...
                } else {
                    //System.out.println("Potential move cannot be done - piece on square two spaces forward");
                }

                // if opponents piece is diagonal left
                var sqDirectlyDiagonalLeft = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForwardLeft));
                if (sqDirectlyDiagonalLeft != null && sqDirectlyDiagonalLeft.isOccupiedByPiece()) {
                    //System.out.println("Potential move has a piece to take diagonal forward-left");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForwardLeft));
                } else {
                    //System.out.println("Potential move cannot be done - no piece to take on square forward-left");
                }

                // if opponents piece is diagonal right
                var sqDirectlyDiagonalRight = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForwardRight));
                if (sqDirectlyDiagonalRight != null && sqDirectlyDiagonalRight.isOccupiedByPiece()) {
                    //System.out.println("Potential move has a piece to take diagonal forward-left");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForwardRight));
                } else {
                    //System.out.println("Potential move cannot be done - no piece to take on square forward-left");
                }

                // is pawn blocked either two squares in front or one square in front?

                // is pawn at 'en passant' square, has opponent moves a near pawn two squares the previous turn?
                if (sqDirectlyDiagonalLeft != null
                        && ChessUtil.isEnPassantPossible()
                        && sqDirectlyDiagonalLeft.getName().equals(ChessUtil.getEnPassantSquare().getName())) {
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForwardLeft));

                } else if (sqDirectlyDiagonalRight != null
                        && ChessUtil.isEnPassantPossible()
                        && sqDirectlyDiagonalRight.getName().equals(ChessUtil.getEnPassantSquare().getName())) {
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForwardRight));

                }

                return possibleMovesList;
            }
        } else if (Objects.equals(this.colour, "black")) {
            while (getXCoord() >= 1 && getXCoord() <= 7 && getYCoord() >= 1 && getYCoord() <= 7) {

                // is pawn on starting pos? then check two moves ahead
                int xCoordForward = (int) (getXCoord());
                int yCoordForward = (int) (getYCoord() - 1);
                int yCoordForwardStartingLeap = (int) (getYCoord() - 2);
                int xCoordForwardLeft = (int) (getXCoord() + 1);
                int yCoordForwardLeft = (int) (getYCoord() - 1);
                int xCoordForwardRight = (int) (getXCoord() - 1);
                int yCoordForwardRight = (int) (getYCoord() - 1);

                // if no piece is placed one space ahead
                var sqOneInFront = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForward, yCoordForward));
                if (sqOneInFront != null && !sqOneInFront.isOccupiedByPiece()) {
                    //System.out.println("Potential move pawn one space forward has space to move");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForward, yCoordForward));
                } else {
                    //System.out.println("Potential move cannot be done - piece on square one space forward");
                }

                // if piece is on row 1 and no piece is placed two spaces ahead
                var sqTwoSpacesInFront = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForward, yCoordForwardStartingLeap));
                if (getYCoord() == 6
                        && sqOneInFront != null
                        && !sqOneInFront.isOccupiedByPiece()
                        && sqTwoSpacesInFront != null
                        && !sqTwoSpacesInFront.isOccupiedByPiece()) {
                    //System.out.println("Potential move pawn to two spaces ahead has space to move");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForward, yCoordForwardStartingLeap));
                    //ChessUtil.flagNextForEnPassant(sqTwoSpacesInFront);
                } else {
                    //System.out.println("Potential move cannot be done - piece on square two spaces forward");
                }

                // if opponents piece is diagonal left
                var sqDirectlyDiagonalLeft = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForwardLeft));
                if (sqDirectlyDiagonalLeft != null && sqDirectlyDiagonalLeft.isOccupiedByPiece()) {
                    //System.out.println("Potential move has a piece to take diagonal forward-left");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForwardLeft));
                } else {
                    //System.out.println("Potential move cannot be done - no piece to take on square forward-left");
                }

                // if opponents piece is diagonal right
                var sqDirectlyDiagonalRight = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForwardRight));
                if (sqDirectlyDiagonalRight != null && sqDirectlyDiagonalRight.isOccupiedByPiece()) {
                    //System.out.println("Potential move has a piece to take diagonal forward-left");
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForwardRight));
                } else {
                    //System.out.println("Potential move cannot be done - no piece to take on square forward-left");
                }

                // is pawn blocked either two squares in front or one square in front?

                // is pawn at 'en passant' square, has opponent moves a near pawn two squares the previous turn?
                // if (sqDirectlyDiagonalLeft != null) System.out.println(sqDirectlyDiagonalLeft.getName());
                // if (ChessUtil.isEnPassantPossible()) System.out.println(ChessUtil.getEnPassantSquare().getName());
                if (sqDirectlyDiagonalLeft != null
                        && ChessUtil.isEnPassantPossible()
                        && sqDirectlyDiagonalLeft.getName().equals(ChessUtil.getEnPassantSquare().getName())) {
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForwardLeft));

                } else if (sqDirectlyDiagonalRight != null
                        && ChessUtil.isEnPassantPossible()
                        && sqDirectlyDiagonalRight.getName().equals(ChessUtil.getEnPassantSquare().getName())) {
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForwardRight));
                }

                return possibleMovesList;
            }
        }
        return null;
    }

    @Override
    public char getNotation() {
        return (char) (104 - getXCoord());
    }
}
