package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.ChessBoard;

import java.util.ArrayList;
import java.util.List;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class King extends Piece {

    public King(String colour, int posX, int posY) {
        super(colour, posX, posY, "King");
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
        String squareKey = null;
        Square checkSquare = null;

        modifiedXCoord = getXCoord() + i;
        modifiedYCoord = getYCoord() + i;
        squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedXCoord = getXCoord() + i;
        squareKey = generateSquareNameFromCoordinates(modifiedXCoord, getYCoord());
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedXCoord = getXCoord() + i;
        modifiedYCoord = getYCoord() - i;
        squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedXCoord = getXCoord() - i;
        squareKey = generateSquareNameFromCoordinates(modifiedXCoord, getYCoord());
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedXCoord = getXCoord() - i;
        modifiedYCoord = getYCoord() - i;
        squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedYCoord = getYCoord() - i;
        squareKey = generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord);
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedXCoord = getXCoord() - i;
        modifiedYCoord = getYCoord() + i;
        squareKey = generateSquareNameFromCoordinates(modifiedXCoord, modifiedYCoord);
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        modifiedYCoord = getYCoord() + i;
        squareKey = generateSquareNameFromCoordinates(getXCoord(), modifiedYCoord);
        checkSquare = ChessBoard.getSquare(squareKey);
        if (checkSquare != null) {
            possibleMovesList.add(squareKey);
        }

        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'K';
    }
}
