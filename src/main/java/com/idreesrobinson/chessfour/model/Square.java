package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.model.chessUtil;
import javafx.scene.layout.StackPane;

public class Square extends StackPane {

    final private int X_COORDINATE;
    final private int Y_COORDINATE;
    final private String NOTATION_BASED_SQUARE_NAME;

    private boolean containsPiece = false;
    private String nameOfPiecePlaced = "No piece placed";

    public Square(int x, int y) {
        this.X_COORDINATE = x;
        this.Y_COORDINATE = y;
        this.NOTATION_BASED_SQUARE_NAME = generateSquareNameFromCoordinates(x, y);
    }

    public static String generateSquareNameFromCoordinates(int x, int y) {
        return chessUtil.convertToChessCoordinates(x, y);
    }


    public boolean isPiecePlaced() {
        return containsPiece;
    }

    public void addPiece(Piece piece) {
        //System.out.println("adding " + piece.getName());
        this.getChildren().add(piece);
        this.containsPiece = true;
        this.nameOfPiecePlaced = piece.getName();
        piece.moveToSquare(this.getX(), this.getY());
        //System.out.println("added " + getPlacedPieceName() + " to position " + this.getName());

    }

    public void removePiece() {
        //System.out.println("removing " + getPlacedPieceName() + " from " + this);
        this.getChildren().remove(0);
        this.containsPiece = false;
        this.nameOfPiecePlaced = "No piece placed";

        // remove the piece off the board ...
    }

    @Override
    public String toString() {
        return "Square " + getName();// + (isPiecePlaced() ? " has the " + nameOfPiecePlaced + " placed on it" : "");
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
