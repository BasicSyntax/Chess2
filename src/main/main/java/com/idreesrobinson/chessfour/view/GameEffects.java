package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.model.Piece;
import javafx.geometry.Insets;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

public class GameEffects {

    static Color colourCanMakeMove = Color.web("#25D031");
    Color colourCanTakePiece = Color.web("#D0254D");
    //Color colourCanDefend = Color.web("#c2b998");

    public static void highlightClickedPiece(Piece clickedPiece){
        DropShadow borderGlow = new DropShadow();
        borderGlow.setColor(Color.BLACK);
        borderGlow.setOffsetX(0f);
        borderGlow.setOffsetY(0f);
        clickedPiece.setEffect(borderGlow);
    }
    public static void highlightSquare(Square square){
        Glow glow = new Glow();
        glow.setLevel(0.3);
        square.setEffect(glow);
        square.setBorder(new Border(
                new BorderStroke(Color.BLACK,
                BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY,
                new BorderWidths(1.2))));

        square.setBackground(new Background(new BackgroundFill(colourCanMakeMove, CornerRadii.EMPTY, Insets.EMPTY)));


    }

    public static void unhighlightClickedPiece(Piece clickedPiece) {
        if (clickedPiece == null) {
            System.out.println("Attempted to unhighlight a null piece");
            return;
        }
        clickedPiece.setEffect(null);
        for (var pm : clickedPiece.getPossibleMoves()) {
            unhighlightSquare(ChessBoard.getSquare(pm));
            System.out.println("Unhighlight " + pm + " Square");
        }
    }

    private static void unhighlightSquare(Square sq) {
        if (sq == null) {
            System.out.println("Attempted to unhighlight a null square");
            return;
        }
        sq.setEffect(new Glow(0));

        // if coords add to even then make burgandy else dust
        sq.setBackground(new Background(new BackgroundFill(colourCanMakeMove, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    public void highlightAttackablePieceSquares(){}
    public void highlightDefendablePieceSquares(){}
}
