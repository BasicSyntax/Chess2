package com.idreesrobinson.chessfour.model;

public class Bishop extends Piece {

    public Bishop(String colour, int posX, int posY) {
        super(colour, posX, posY, "Bishop");
        setImage();
    }
}
