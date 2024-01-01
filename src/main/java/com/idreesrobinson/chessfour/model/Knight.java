package com.idreesrobinson.chessfour.model;

import java.util.ArrayList;
import java.util.List;

import static com.idreesrobinson.chessfour.model.Square.generateSquareNameFromCoordinates;

public class Knight extends Piece {

    public Knight(String colour, int posX, int posY) {
        super(colour, posX, posY, "Knight");
        setImage();
    }

    @Override
    public List<String> getPossibleMoves() {
        var possibleMovesList = new ArrayList<String>();

        class KnightMoveProcesser {
            private int xCoordCorner;
            private int yCoordCorner;
            private int xDisplacement;
            private int yDisplacement;

            void assessCornerMoves(int xDiag, int yDiag) {
                xCoordCorner = getXCoord() + xDiag;
                yCoordCorner = getYCoord() + yDiag;

                // if modified x coord is positively displaced from piece x coord
                if (xDiag > 0) {
                    xDisplacement = 1;
                    addCornerMoves(xCoordCorner + xDisplacement, yCoordCorner);
                }
                // if modified x coord is negatively displaced from piece x coord
                else if (xDiag < 0) {
                    xDisplacement = -1;
                    addCornerMoves(xCoordCorner + xDisplacement, yCoordCorner);
                }

                // if modified y coord is positively displaced from piece y coord
                if (yDiag > 0) {
                    yDisplacement = 1;
                    addCornerMoves(xCoordCorner, yCoordCorner + yDisplacement);
                }
                // if modified x coord is negatively displaced from piece x coord
                else if (yDiag < 0) {
                    yDisplacement = -1;
                    addCornerMoves(xCoordCorner, yCoordCorner + yDisplacement);
                }

                return;
            }

            private void addCornerMoves(final int xCornerCoordinate, final int yCornerCoordinate) {
                if (xCornerCoordinate >= 0
                        && xCornerCoordinate < 8
                        && yCornerCoordinate >= 0
                        && yCornerCoordinate < 8) {
                    possibleMovesList.add(generateSquareNameFromCoordinates(xCornerCoordinate, yCornerCoordinate));
                }
            }
        }

        // double for loop to loop through four corners around the knight
        // constraint checks will occur during inner member method
        for (int i = -1; i <= 1; i += 2) {
            for (int j = -1; j <= 1; j += 2) {
                new KnightMoveProcesser().assessCornerMoves(i, j);
            }
        }

        return possibleMovesList;
    }

    @Override
    public char getNotation() {
        return 'N';
    }
}
