package com.idreesrobinson.chessfour.model;

public class Queen extends Piece {

    public Queen(String colour, int posX, int posY) {
        super(colour, posX, posY, "Queen");
        setImage();
    }
}
