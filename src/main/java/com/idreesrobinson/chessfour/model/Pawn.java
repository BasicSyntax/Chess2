package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.view.Square;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.idreesrobinson.chessfour.view.Square.generateSquareNameFromCoordinates;

public class Pawn extends Piece {

    public Pawn(String colour, int posX, int posY) {
        super(colour, posX, posY, "Pawn");
        setImage();
    }


    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();
        if(Objects.equals(this.colour, "white")){

            // is pawn on starting pos? then check two moves ahead
            possibleMovesList.add(generateSquareNameFromCoordinates((int) (getXCoord()), (int) getYCoord() + 1));
            possibleMovesList.add(generateSquareNameFromCoordinates((int) (getXCoord()), (int) getYCoord() + 2));

            // is pawn blocked either two squares in front or one square in front?

            // is pawn at 'en passant' square, has opponent moves a near pawn two squares the previous turn?

            return possibleMovesList;
        }
        return null;
    }
}
