package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.model.Piece;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;

public class GameEffects {

    public static void highlightClickedPiece(Piece clickedPiece){
        DropShadow borderGlow = new DropShadow();
        borderGlow.setColor(Color.BLACK);
        borderGlow.setOffsetX(0f);
        borderGlow.setOffsetY(0f);
        clickedPiece.setEffect(borderGlow);
    }
    public void highlightMoveableSquares(){}
    public void highlightAttackablePieceSquares(){}
    public void highlightDefendablePieceSquares(){}
}
