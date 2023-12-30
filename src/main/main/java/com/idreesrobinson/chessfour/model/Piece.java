package com.idreesrobinson.chessfour.model;

import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.List;

public class Piece extends ImageView {
    final protected String PIECE_TYPE;
    final protected String colour;
    private int posX;
    private int poxY;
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
        this.posX = x;
        return this;
    }

    public Piece setYCoord(int y) {
        this.poxY = y;
        return this;
    }



    public int getXCoord() {
        return posX;
    }

    public int getYCoord() {
        return poxY;
    }

    public String getColour() {
        return this.colour;
    }

    public List<String> getPossibleMoves() {
        return null;
    }

    public String getName() {
        return getType()
                + " "
                + chessUtil.convertToChessCoordinates(this.posX, this.poxY);
    }

    public String getLocation() {
        var loc = chessUtil.convertToChessCoordinates(this.posX, this.poxY);
        //System.out.println("Attempted to get piece location : " + loc);
        return loc;
    }
}
