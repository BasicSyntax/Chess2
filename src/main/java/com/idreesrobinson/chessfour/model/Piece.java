package com.idreesrobinson.chessfour.model;

import com.idreesrobinson.chessfour.controller.ViewController;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.List;

public class Piece extends ImageView {
    final protected String PIECE_TYPE;
    final protected String colour;
    final private int posX;
    final private int poxY;
    private int X_COORDINATE;
    private int Y_COORDINATE;

    public Piece(String colour, int posX, int posY, String piece_type) {
        this.colour = colour;
        this.posX = posX;
        this.poxY = posY;
        this.PIECE_TYPE = piece_type;
    }

    @Override
    public Node getStyleableNode() {
        return super.getStyleableNode();
    }


    public void setPiece(Image image) {
        this.setImage(image);
    }

    public void setImage() {
        this.setPiece(new Image(this.colour + "" + this.PIECE_TYPE + ".png"));

    }

    public String getType() {
        return PIECE_TYPE;
    }

    @Override
    public String toString() {
        return PIECE_TYPE;
    }

    public Piece setXCoord(int x) {
        this.X_COORDINATE = x;
        return this;
    }

    public Piece setYCoord(int y) {
        this.Y_COORDINATE = y;
        return this;
    }

    public String getColour() {
        return this.colour;
    }

    public void showPossibleMoves(boolean toHighlight) {
        List<String> possibleMoves = getPossibleMoves();

        if(possibleMoves == null) return;
        for (var square : possibleMoves) {
            ViewController.highlightSquare(square);
        }
    }

    private List<String> getPossibleMoves() {
        return null;
    }
}
