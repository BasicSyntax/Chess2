package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.controller.GameController;
import com.idreesrobinson.chessfour.model.Piece;
import com.idreesrobinson.chessfour.model.Square;
import javafx.geometry.Insets;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class GameEffects {

    private static final Color colourCanMakeMove = Color.web("#8CDA95"); // light green
    private static final Color colourCanTakePiece = Color.web("#C36A79"); // light red
    private static final Color colourCanDefendPiece = Color.web("#22AAC8"); // light blue
    //Color colourCanDefend = Color.web("#c2b998");

    public static void highlightClickedPiece(Piece clickedPiece) {
        DropShadow borderGlow = new DropShadow();
        borderGlow.setColor(Color.BLACK);
        borderGlow.setOffsetX(0f);
        borderGlow.setOffsetY(0f);
        clickedPiece.setEffect(borderGlow);
    }

    public static void highlightSquareMovement(Square square) {
        baseHighlight(colourCanMakeMove, square);
    }

    public static void highlightSquareDefend(Square square) {
        baseHighlight(colourCanDefendPiece, square);
    }

    public static void highlightSquareAttack(Square square) {
        baseHighlight(colourCanTakePiece, square);
    }

    private static void baseHighlight(Color colour, Square square){
        Glow glow = new Glow();
        glow.setLevel(0.3);
        square.setEffect(glow);
        square.setBorder(new Border(
                new BorderStroke(Color.BLACK,
                        BorderStrokeStyle.SOLID,
                        CornerRadii.EMPTY,
                        new BorderWidths(1.2))));

        ChessBoard.setSquareToLightColour(square);
        square.setBackground(new Background(new BackgroundFill(colour, CornerRadii.EMPTY, Insets.EMPTY)));

    }

    public static void unhighlightClickedPiece(Piece clickedPiece) {
        if (clickedPiece == null) {
            return;
        }
        clickedPiece.setEffect(null);
        var moves = clickedPiece.getPossibleMoves();
        if (moves == null) { GameController.resetClick(); return;}
            for (var pm : moves) {
                unhighlightSquare(ChessBoard.getSquare(pm));
                //System.out.println("Unhighlight " + pm + " Square");
            }

    }

    private static void unhighlightSquare(Square sq) {
        if (sq == null) {
            return;
        }
        sq.setEffect(new Glow(0));
        if ((sq.getX() + sq.getY()) % 2 == 0)
            ChessBoard.setSquareToDarkColour(sq);
        else
            ChessBoard.setSquareToLightColour(sq);
    }

    public void highlightAttackablePieceSquares() {
    }

    public void highlightDefendablePieceSquares() {
    }
}
