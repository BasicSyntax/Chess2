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

        if (getXCoord() < 0 || getXCoord() > 7 || getYCoord() < 0 || getYCoord() > 7) {
            return possibleMovesList;
        }


        int yForwardOneSpace = 0;
        int yForwardTwoSpaces = 0;
        int xLeftOneSpace = 0;
        int xRightOneSpace = 0;
        int startingRow = 0;

        if (Objects.equals(this.colour, "white")) {

            yForwardOneSpace = 1;
            yForwardTwoSpaces = 2;
            xLeftOneSpace = -1;
            xRightOneSpace = 1;
            startingRow = 1;
        } else if (Objects.equals(this.colour, "black")) {

            yForwardOneSpace = -1;
            yForwardTwoSpaces = -2;
            xLeftOneSpace = 1;
            xRightOneSpace = -1;
            startingRow = 6;
        } else {
            System.out.println("ERROR : Piece is neither white not black : " + this.colour);
        }

        // set coordinate displacements
        int xCoordForward = (int) (getXCoord());
        int yCoordForward = (int) (getYCoord() + yForwardOneSpace);
        int yCoordForwardStartingLeap = (int) (getYCoord() + yForwardTwoSpaces);
        int xCoordForwardLeft = (int) (getXCoord() + xLeftOneSpace);
        int xCoordForwardRight = (int) (getXCoord() + xRightOneSpace);

        // if no piece is placed one space ahead
        var sqOneInFront = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForward, yCoordForward));
        if (sqOneInFront != null && !sqOneInFront.isOccupiedByPiece()) {
            possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForward, yCoordForward));
        }

        // if piece is on starting row and no piece is placed two spaces ahead
        var sqTwoSpacesInFront = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForward, yCoordForwardStartingLeap));
        if (getYCoord() == startingRow
                && sqOneInFront != null
                && !sqOneInFront.isOccupiedByPiece()
                && sqTwoSpacesInFront != null
                && !sqTwoSpacesInFront.isOccupiedByPiece()) {
            possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForward, yCoordForwardStartingLeap));
            // ChessUtil.flagNextForEnPassant(sqTwoSpacesInFront, sqOneInFront); // should only flag if this move is made...
        }

        // if opponents piece can be taken diagonally left
        var sqDirectlyDiagonalLeft = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForward));
        if (sqDirectlyDiagonalLeft != null && sqDirectlyDiagonalLeft.isOccupiedByPiece()) {
            possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForward));
        }

        // if opponents piece can be taken diagonally right
        var sqDirectlyDiagonalRight = ChessBoard.getSquare(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForward));
        if (sqDirectlyDiagonalRight != null && sqDirectlyDiagonalRight.isOccupiedByPiece()) {
            possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForward));
        }

        // is pawn at 'en passant' square, has opponent moves a near pawn two squares the previous turn?
        if (sqDirectlyDiagonalLeft != null
                && ChessUtil.isEnPassantPossible()
                && sqDirectlyDiagonalLeft.getName().equals(ChessUtil.getEnPassantSquare().getName())) {
            possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardLeft, yCoordForward));

        } else if (sqDirectlyDiagonalRight != null
                && ChessUtil.isEnPassantPossible()
                && sqDirectlyDiagonalRight.getName().equals(ChessUtil.getEnPassantSquare().getName())) {
            possibleMovesList.add(generateSquareNameFromCoordinates(xCoordForwardRight, yCoordForward));

        }

        return possibleMovesList;

    }

    @Override
    public char getNotation() {
        return (char) (104 - getXCoord());
    }
}
