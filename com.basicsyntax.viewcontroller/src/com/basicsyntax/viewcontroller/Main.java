package com.basicsyntax.viewcontroller;

import com.basicsyntax.logic.BasicComponent;
import com.basicsyntax.userinterface.GenerateView;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello world!");

        BasicComponent bc = new BasicComponent("KingPiece");
        System.out.println(bc.getComponent());

        GenerateView.generate();


    }
}