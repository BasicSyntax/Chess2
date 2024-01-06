package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.ChessBoard;

import java.util.ArrayList;
import java.util.List;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class Queen extends Piece {

    public Queen(String colour, int posX, int posY) {
        super(colour, posX, posY, "Queen");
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
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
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
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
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
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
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
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }


        // check horizontal moves along the X axis
        // both positive and negative motion
        i = 1;
        modifiedXCoord = 1;
        while (modifiedXCoord >= 0 && modifiedXCoord < 8) {
            modifiedXCoord = getXCoord() + i;
            String squareKey = generateSquareNameFromCoordinates(modifiedXCoord, getYCoord());
            var checkSquare = ChessBoard.getSquare(squareKey);
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        i = 1;
        modifiedXCoord = getXCoord() - i;
        while (modifiedXCoord >= 0 && modifiedXCoord < 8) {
            modifiedXCoord = getXCoord() - i;
            String squareKey = generateSquareNameFromCoordinates(modifiedXCoord, getYCoord());
            var checkSquare = ChessBoard.getSquare(squareKey);
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        // check horizontal moves along the Y axis
        // both positive and negative motion
        i = 1;
        modifiedYCoord = getYCoord() + i;
        while (modifiedYCoord >= 0 && modifiedYCoord < 8) {
            modifiedYCoord = getYCoord() + i;
            String squareKey = generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord);
            var checkSquare = ChessBoard.getSquare(squareKey);
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        i = 1;
        modifiedYCoord = getYCoord() - i;
        while (modifiedYCoord >= 0 && modifiedYCoord < 8) {
            modifiedYCoord = getYCoord() - i;
            String squareKey = generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord);
            var checkSquare = ChessBoard.getSquare(squareKey);
            if (checkSquare == null) {
                break;
            }
            possibleMovesList.add(squareKey);
            if (checkSquare.isOccupiedByPiece()) {
                break;
            }
            i++;
        }

        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'Q';
    }
}
