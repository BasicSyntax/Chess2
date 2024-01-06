package com.idreesrobinson.chessfour.model;

import java.util.ArrayList;
import java.util.List;

public class King extends Piece {

    public King(String colour, int posX, int posY) {
        super(colour, posX, posY, "King");
        setImage();
    }

    @Override
    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();
        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'K';
    }
}
