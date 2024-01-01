package com.idreesrobinson.chessfour.model;

public class chessUtil {

    public static String convertToChessCoordinates(int x, int y){
        return String.valueOf((char) (104 - x)) + (y + 1);
    }

    public void isEnPassant() {

    }

    public void isCastleAvailable() {

    }

    public void isKingChecked() {

    }

    public void isKingCheckmated() {

    }
}
