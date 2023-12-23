package com.idreesrobinson.chessfour.model;

public class King extends Piece {

    public King(String colour, int posX, int posY) {
        super(colour, posX, posY, "King");
        setImage();
    }
}
