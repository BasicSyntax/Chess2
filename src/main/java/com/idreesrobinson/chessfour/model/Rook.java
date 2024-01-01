package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.ChessBoard;

import java.util.ArrayList;
import java.util.List;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class Rook extends Piece {

    public Rook(String colour, int posX, int posY) {
        super(colour, posX, posY, "Rook");
        setImage();
    }

    @Override
    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();

        // check horizontal moves along the X axis
        // both positive and negative motion
        int i = 1;
        int modifiedXCoord = getXCoord() + i;
        while (modifiedXCoord >= 0 && modifiedXCoord < 8) {
            var checkSquare = ChessBoard.getSquare(generateSquareNameFromCoordinates(modifiedXCoord, getYCoord()));
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                possibleMovesList.add(generateSquareNameFromCoordinates(modifiedXCoord, getYCoord()));
                break;
            }
            possibleMovesList.add(generateSquareNameFromCoordinates(modifiedXCoord, getYCoord()));
            i++;
            modifiedXCoord = getXCoord() + i;
        }

        i = 1;
        modifiedXCoord = getXCoord() - i;
        while (modifiedXCoord >= 0 && modifiedXCoord < 8) {
            var checkSquare = ChessBoard.getSquare(generateSquareNameFromCoordinates(modifiedXCoord, getYCoord()));
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                possibleMovesList.add(generateSquareNameFromCoordinates(modifiedXCoord, getYCoord()));
                break;
            }
            possibleMovesList.add(generateSquareNameFromCoordinates(modifiedXCoord, getYCoord()));
            i++;
            modifiedXCoord = getXCoord() - i;
        }

        // check horizontal moves along the Y axis
        // both positive and negative motion
        i = 1;
        int modifiedYCoord = getYCoord() + i;
        while (modifiedYCoord >= 0 && modifiedYCoord < 8) {
            var checkSquare = ChessBoard.getSquare(generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord));
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                possibleMovesList.add(generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord));
                break;
            }
            possibleMovesList.add(generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord));
            i++;
            modifiedYCoord = getYCoord() + i;
        }

        i = 1;
        modifiedYCoord = getYCoord() - i;
        while (modifiedYCoord >= 0 && modifiedYCoord < 8) {
            var checkSquare = ChessBoard.getSquare(generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord));
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                possibleMovesList.add(generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord));
                break;
            }
            possibleMovesList.add(generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord));
            i++;
            modifiedYCoord = getYCoord() - i;
        }

        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'R';
    }
}
