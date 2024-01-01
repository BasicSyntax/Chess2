package com.idreesrobinson.chessfour.model;

import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {

    public Queen(String colour, int posX, int posY) {
        super(colour, posX, posY, "Queen");
        setImage();
    }

    @Override
    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();
        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'Q';
    }
}
