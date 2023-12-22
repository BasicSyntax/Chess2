package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.model.gamemodels.Piece;
import javafx.scene.layout.StackPane;

public class Square extends StackPane {

    final private int X_COORDINATE;
    final private int Y_COORDINATE;
    final private String NOTATION_BASED_SQUARE_NAME;

    private boolean containsPiece;
    private String nameOfPiecePlaced = "No piece placed";

    public Square(int x, int y) {
        this.X_COORDINATE = x;
        this.Y_COORDINATE = y;
        this.NOTATION_BASED_SQUARE_NAME = String.valueOf((char) (x + 97)) + (y + 1);
        this.containsPiece = false;
        System.out.println(this);
    }

    public boolean isPiecePlaced() {
        return containsPiece;
    }

    public void addPiece(Piece piece) {
        this.containsPiece = true;
        this.nameOfPiecePlaced = piece.getType();
        System.out.println("added " + getPlacedPieceName() + " to position " + this.getName());
    }

    public void movePiece() {
        this.nameOfPiecePlaced = "No piece placed";
    }

    @Override
    public String toString() {
        return "Square " + getName() + (isPiecePlaced() ? " has the " + nameOfPiecePlaced + " placed on it" : "");
    }

    public String getPlacedPieceName() {
        return this.nameOfPiecePlaced;
    }


    public String getName() {
        return NOTATION_BASED_SQUARE_NAME;
    }

    public int getX() {
        return X_COORDINATE;
    }

    public int getY() {
        return Y_COORDINATE;
    }
}
