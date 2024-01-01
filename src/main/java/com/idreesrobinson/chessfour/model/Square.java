package com.idreesrobinson.chessfour.model;

import javafx.scene.layout.StackPane;

public class Square extends StackPane {

    final private int X_COORDINATE;
    final private int Y_COORDINATE;
    final private String NOTATION_BASED_SQUARE_NAME;

    private boolean isOccupiedByPiece = false;
    private String nameOfPiecePlaced = "No piece placed";

    public Square(int x, int y) {
        this.X_COORDINATE = x;
        this.Y_COORDINATE = y;
        this.NOTATION_BASED_SQUARE_NAME = generateSquareNameFromCoordinates(x, y);
    }

    public static String generateSquareNameFromCoordinates(int x, int y) {
        return chessUtil.convertToChessCoordinates(x, y);
    }


    public boolean isOccupiedByPiece() {
        if(isOccupiedByPiece) return true;
        return false;
    }

    public void addPiece(Piece piece) {
        this.getChildren().add(piece);
        this.isOccupiedByPiece = true;
        this.nameOfPiecePlaced = piece.getName();
        piece.moveToSquare(this.getX(), this.getY());

    }

    public void removePiece() {
        this.getChildren().remove(0);
        this.isOccupiedByPiece = false;
        this.nameOfPiecePlaced = "No piece placed";
    }

    @Override
    public String toString() {
        return "Square " + getName();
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
