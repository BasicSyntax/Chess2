package com.idreesrobinson.chessfour.model;

public class ChessUtil {
    private static boolean isEnPassantPossibleForNextMove = false;
    private static Square whichSquareMayMakeEnpassant;

    public static String convertToChessCoordinates(int x, int y){
        return String.valueOf((char) (104 - x)) + (y + 1);
    }

    public static void flagNextForEnPassant(Square sq) {
        isEnPassantPossibleForNextMove = true;
        whichSquareMayMakeEnpassant = sq;
    }

    public static boolean isEnPassantPossible(){
        return isEnPassantPossibleForNextMove;
    }

    public static void endOfTurn(){
        isEnPassantPossibleForNextMove = false;
        whichSquareMayMakeEnpassant = null;
    }

    public static Square getEnPassantSquare(){
        return whichSquareMayMakeEnpassant;
    }

    public static void isCastleAvailable() {

    }

    public static void isKingChecked() {

    }

    public static void isKingCheckmated() {

    }
}
