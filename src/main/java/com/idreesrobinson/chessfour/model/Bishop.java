package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.ChessBoard;

import java.util.ArrayList;
import java.util.List;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class Bishop extends Piece {

    public Bishop(String colour, int posX, int posY) {
        super(colour, posX, posY, "Bishop");
        setImage();
    }

    @Override
    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();

        // check diagonal moves
        // positive X and Y motion
        int i = 1;
        int modifiedXCoord = 1;
        int modifiedYCoord = 1;
        while (modifiedXCoord >= 0
                && modifiedXCoord < 8
                && modifiedYCoord >= 0
                && modifiedYCoord < 8) {
            modifiedXCoord = getXCoord() + i;
            modifiedYCoord = getYCoord() + i;
            String squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
            var checkSquare = ChessBoard.getSquare(squareKey);
            possibleMovesList.add(squareKey);
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        // positive X, negative Y motion
        i = 1;
        modifiedXCoord = 1;
        modifiedYCoord = 1;
        while (modifiedXCoord >= 0
                && modifiedXCoord < 8
                && modifiedYCoord >= 0
                && modifiedYCoord < 8) {
            modifiedXCoord = getXCoord() + i;
            modifiedYCoord = getYCoord() - i;
            String squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
            var checkSquare = ChessBoard.getSquare(squareKey);
            possibleMovesList.add(squareKey);
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        // negative X, positive Y motion
        i = 1;
        modifiedXCoord = 1;
        modifiedYCoord = 1;
        while (modifiedXCoord >= 0
                && modifiedXCoord < 8
                && modifiedYCoord >= 0
                && modifiedYCoord < 8) {
            modifiedXCoord = getXCoord() - i;
            modifiedYCoord = getYCoord() + i;
            String squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
            var checkSquare = ChessBoard.getSquare(squareKey);
            possibleMovesList.add(squareKey);
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        // negative X, negative Y motion
        i = 1;
        modifiedXCoord = 1;
        modifiedYCoord = 1;
        while (modifiedXCoord >= 0
                && modifiedXCoord < 8
                && modifiedYCoord >= 0
                && modifiedYCoord < 8) {
            modifiedXCoord = getXCoord() - i;
            modifiedYCoord = getYCoord() - i;
            String squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
            var checkSquare = ChessBoard.getSquare(squareKey);
            possibleMovesList.add(squareKey);
            if (checkSquare == null || checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'B';
    }
}
