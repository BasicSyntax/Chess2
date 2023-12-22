package com.idreesrobinson.chessfour.model.gamemodels;

public class Pawn extends Piece {

    public Pawn(String color, int posX, int posY, String piece_type) {
        super(color, posX, posY, piece_type);
        setImage();
    }
}
