package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.model.chessUtil;
import javafx.scene.layout.StackPane;

public class Square extends StackPane {

    final private int X_COORDINATE;
    final private int Y_COORDINATE;
    final private String NOTATION_BASED_SQUARE_NAME;

    private boolean containsPiece;
    private String nameOfPiecePlaced = "No piece placed";

    public Square(int x, int y, String squareName) {
        this.X_COORDINATE = x;
        this.Y_COORDINATE = y;
        this.NOTATION_BASED_SQUARE_NAME = squareName;
        this.containsPiece = false;
    }

    public static String generateSquareNameFromCoordinates(int x, int y) {
        return chessUtil.convertToChessCoordinates(x, y);
    }


    public boolean isPiecePlaced() {
        return containsPiece;
    }

    public void addPiece(Piece piece) {
        this.containsPiece = true;
        this.nameOfPiecePlaced = piece.getName();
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
