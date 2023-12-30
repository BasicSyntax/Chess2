package com.idreesrobinson.chessfour.model;

public class chessUtil {

    public static String convertToChessCoordinates(int x, int y){
        return String.valueOf((char) (x + 97)) + (y + 1);
    }
}
