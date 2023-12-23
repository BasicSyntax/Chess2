package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.Square;

import java.util.List;
import java.util.Objects;

public class Pawn extends Piece {

    public Pawn(String colour, int posX, int posY) {
        super(colour, posX, posY, "Pawn");
        setImage();
    }


    private List<Square> getPossibleMoves() {
        if(Objects.equals(this.colour, "white")){}
        return null;
    }
}
