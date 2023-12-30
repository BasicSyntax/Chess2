package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.model.*;
import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

import static com.idreesrobinson.chessfour.view.Square.generateSquareNameFromCoordinates;

public class ChessBoard {

    public static Map<String, Square> squares = new HashMap<>();
    public GridPane chessBoard;
    private static final Color color1 = Color.web("#c2b998");
    private static final Color color2 = Color.web("#724319");

    public ChessBoard(GridPane chessBoard) {
        this.chessBoard = chessBoard;

        makeBoard(this.chessBoard);
    }

    public static Square getSquare(String key) {
        return squares.get(key);
    }

    private void makeBoard(GridPane chessBoard) {
        for (int i = 0; i < 8; i++) { // for (int i = 7; i > 0; i--) { // for reverse
            for (int j = 0; j < 8; j++) { // for (int j = 7; j > 0; j--) { // for reverse
                String squareName = generateSquareNameFromCoordinates(i, j);
                Square square = new Square(i, j, squareName);
                //square.setName("Square" + i + j);
                square.setPrefHeight(65);
                square.setPrefWidth(65);
                square.setBorder(new Border(new BorderStroke(Color.BLACK,
                        BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));


                if ((i + j) % 2 == 0) {
                    setSquareToDarkColour(square);
                } else {
                    setSquareToLightColour(square);
                }

                //chessBoard.add(square, 8 - i, 8 - j, 1, 1);
                squares.put(squareName, square);
            }
        }
        System.out.println(squares);
        //addPieces();
        setChessBoardWhiteOnBottom();
       // setChessBoardBlackOnBottom();
    }

    private void setChessBoardWhiteOnBottom(){
        Square sq = null;
        for(Map.Entry<String, Square> square : squares.entrySet()){
            sq = square.getValue();
            chessBoard.add(sq, 8 - sq.getX(), 8 - sq.getY(), 1, 1);
        }
        addPieces();
    }

    private void setChessBoardBlackOnBottom(){
        Square sq = null;
        for(Map.Entry<String, Square> square : squares.entrySet()){
            sq = square.getValue();
            chessBoard.add(sq, sq.getX(), sq.getY(), 1, 1);
        }
        addPieces();
    }


    public static void setSquareToLightColour(Square square) {
        square.setBackground(new Background(new BackgroundFill(color2, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    public static void setSquareToDarkColour(Square square) {
        square.setBackground(new Background(new BackgroundFill(color1, CornerRadii.EMPTY, Insets.EMPTY)));
    }

    private void addPiece(Square square, Piece piece) {
        square.getChildren().add(piece);
        square.addPiece(piece);
    }

    private void addPieces() {

        Square sq = null;
        for (Map.Entry<String, Square> square : squares.entrySet()) {
            sq = square.getValue();
            //System.out.println(square.getKey() + "/" + sq);
            //}
            //for (var sq : squares) {

            // black pieces first
            var colour = "white";
            if (sq.getY() == 0) {
                if (sq.getX() == 0 || sq.getX() == 7) addPiece(sq, new Rook(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 1 || sq.getX() == 6) addPiece(sq, new Bishop(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 2 || sq.getX() == 5) addPiece(sq, new Knight(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 3) addPiece(sq, new Queen(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 4) addPiece(sq, new King(colour, sq.getX(), sq.getY()));
            }
            if (sq.getY() == 1) addPiece(sq, new Pawn(colour, sq.getX(), sq.getY()));

            // white pieces now
            colour = "black";
            if (sq.getY() == 6) addPiece(sq, new Pawn(colour, sq.getX(), sq.getY()));

            if (sq.getY() == 7) {
                if (sq.getX() == 0 || sq.getX() == 7) addPiece(sq, new Rook(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 1 || sq.getX() == 6) addPiece(sq, new Bishop(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 2 || sq.getX() == 5) addPiece(sq, new Knight(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 3) addPiece(sq, new Queen(colour, sq.getX(), sq.getY()));
                if (sq.getX() == 4) addPiece(sq, new King(colour, sq.getX(), sq.getY()));
            }
        }


    }
}
