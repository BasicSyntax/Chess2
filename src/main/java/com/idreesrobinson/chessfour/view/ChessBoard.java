package com.idreesrobinson.chessfour.view;

import com.idreesrobinson.chessfour.model.gamemodels.Pawn;
import com.idreesrobinson.chessfour.model.gamemodels.Piece;
import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.ArrayList;

public class ChessBoard {

    public GridPane chessBoard;
    public ArrayList<Square> squares = new ArrayList<>();
    String theme;
    Color color1 = Color.web("#c2b998");
    Color color2 = Color.web("#724319");

    public ChessBoard(GridPane chessBoard) {
        this.chessBoard = chessBoard;

        makeBoard(this.chessBoard);
    }


    private void makeBoard(GridPane chessBoard) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Square square = new Square(i, j);
                //square.setName("Square" + i + j);
                square.setPrefHeight(65);
                square.setPrefWidth(65);
                square.setBorder(new Border(new BorderStroke(Color.BLACK,
                        BorderStrokeStyle.SOLID, CornerRadii.EMPTY, BorderWidths.DEFAULT)));


                if ((i + j) % 2 == 0) {
                    square.setBackground(new Background(new BackgroundFill(color1, CornerRadii.EMPTY, Insets.EMPTY)));
                } else {
                    square.setBackground(new Background(new BackgroundFill(color2, CornerRadii.EMPTY, Insets.EMPTY)));
                }

                chessBoard.add(square, i, j, 1, 1);
                squares.add(square);
            }
        }
        addPieces();
    }

    private void addPiece(Square square, Piece piece) {
        square.getChildren().add(piece);
        square.addPiece(piece);
    }

    private void addPieces() {

        for (var sq : squares) {
            if(sq.getName().equals("c2")){
                Pawn a2 = new Pawn("white", sq.getX(), sq.getY(), "Pawn");
                addPiece(sq, a2);
            }
            if(sq.getName().equals("g7")){
                Pawn g7 = new Pawn("black", sq.getX(), sq.getY(), "Pawn");
                addPiece(sq, g7);
            }
        }
    }
}
